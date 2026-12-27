package net.senior.spring.rest.controller;

import net.senior.common.bean.AdminUserBean;
import net.senior.common.bean.ConsumerBean;
import net.senior.common.bean.ProviderUserBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.spring.bl.exception.BusinessException;
import net.senior.rest.api.security.AuthUser;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.TokenService;
import net.senior.spring.rest.dto.LoginRequest;
import net.senior.spring.rest.dto.TokenResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletRequest;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final int MAX_FAILURES = 5;
    private static final long WINDOW_MS = 15 * 60 * 1000L;
    private static final ConcurrentHashMap<String, AttemptWindow> ATTEMPTS = new ConcurrentHashMap<>();

    private final SeniorBLGateway gateway;

    public AuthController(SeniorBLGateway gateway) {
        this.gateway = gateway;
    }

    @PostMapping("/login")
    @PublicAccess
    public TokenResponse login(@RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        if (request == null || blank(request.getRole()) || blank(request.getLogin()) || blank(request.getPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role, login and password are required");
        }
        String ip = httpRequest.getRemoteAddr();
        long now = System.currentTimeMillis();
        AttemptWindow window = ATTEMPTS.compute(ip, (key, current) -> {
            if (current == null || now - current.startedAt > WINDOW_MS) return new AttemptWindow(now, 1);
            return new AttemptWindow(current.startedAt, current.failures + 1);
        });
        if (window.failures > MAX_FAILURES) {
            throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS, "Too many attempts. Try again later.");
        }

        AuthUser user = authenticate(request);
        if (user == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        ATTEMPTS.remove(ip);
        return new TokenResponse(TokenService.issue(user), TokenService.TTL_SECONDS);
    }

    private AuthUser authenticate(LoginRequest request) {
        try {
            return switch (request.getRole()) {
                case "ADMIN" -> {
                    AdminUserBean admin = gateway.authenticateAdmin(request.getLogin(), request.getPassword());
                    yield admin == null ? null : new AuthUser("ADMIN", admin.getId(), null, null);
                }
                case "PROVIDER" -> {
                    ProviderUserBean providerUser = gateway.authenticateProviderUser(request.getLogin(), request.getPassword());
                    yield providerUser == null ? null : new AuthUser("PROVIDER", providerUser.getId(),
                            providerUser.getProviderId(), providerUser.getBranchId());
                }
                case "CONSUMER" -> {
                    ConsumerBean consumer = gateway.authenticateConsumer(request.getLogin(), request.getPassword());
                    yield consumer == null ? null : new AuthUser("CONSUMER", consumer.getId(), null, null);
                }
                default -> null;
            };
        } catch (BusinessException ex) {
            return null;
        }
    }

    private boolean blank(String value) { return value == null || value.isBlank(); }
    private record AttemptWindow(long startedAt, int failures) { }
}
