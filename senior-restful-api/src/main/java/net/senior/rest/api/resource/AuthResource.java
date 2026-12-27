package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;
import net.senior.bll.exception.BusinessException;
import net.senior.rest.api.dto.*;
import net.senior.rest.api.security.*;
import java.util.concurrent.ConcurrentHashMap;
import javax.servlet.http.HttpServletRequest;

@Path("auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource extends BaseResource {
    private static final int MAX_FAILURES = 5;
    private static final long WINDOW_MS = 15 * 60 * 1000;
    private static final ConcurrentHashMap<String, long[]> ATTEMPTS = new ConcurrentHashMap<>();

    @POST
    @Path("login")
    @PermitAll
    public TokenResponse login(LoginRequest request, @Context HttpServletRequest http) {
        body(request);
        String ip = http.getRemoteAddr();
        long now = System.currentTimeMillis();
        long[] attempt = ATTEMPTS.compute(ip, (k, v) -> {
            long[] a = v == null || now - v[1] > WINDOW_MS ? new long[]{0, now} : v;
            a[0]++;
            return a;
        });
        if (attempt[0] > MAX_FAILURES) throw new ClientErrorException("Too many attempts", 429);

        AuthUser user = authenticate(request);
        if (user == null) throw new ClientErrorException("Invalid credentials", 401);
        ATTEMPTS.remove(ip);
        return new TokenResponse(TokenService.issue(user), TokenService.TTL_SECONDS);
    }

    private AuthUser authenticate(LoginRequest r) {
        try {
            if ("ADMIN".equals(r.role)) {
                AdminUserBean a = GATEWAY.authenticateAdmin(r.login, r.password);
                return new AuthUser("ADMIN", a.getId(), null, null);
            }
            if ("PROVIDER".equals(r.role)) {
                ProviderUserBean p = GATEWAY.authenticateProviderUser(r.login, r.password);
                return p == null ? null : new AuthUser("PROVIDER", p.getId(), p.getProviderId(), p.getBranchId());
            }
            ConsumerBean c = "CONSUMER".equals(r.role) ? GATEWAY.authenticateConsumer(r.login, r.password) : null;
            return c == null ? null : new AuthUser("CONSUMER", c.getId(), null, null);
        } catch (BusinessException e) {
            return null;
        }
    }
}
