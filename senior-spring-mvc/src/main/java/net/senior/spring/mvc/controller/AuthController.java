package net.senior.spring.mvc.controller;

import net.senior.spring.bl.SeniorBLGateway;
import net.senior.spring.bl.exception.BusinessException;
import net.senior.common.bean.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import net.senior.spring.mvc.security.SessionUser;

@Controller
public class AuthController {
    private final SeniorBLGateway gateway;

    public AuthController(SeniorBLGateway gateway) {
        this.gateway = gateway;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("role") String role, @RequestParam("login") String login,
                        @RequestParam("password") String password, HttpServletRequest request, Model model) {
        SessionUser user = null;
        try {
            user = authenticate(role, login, password);
        } catch (BusinessException e) {
            // Same message for every failure so accounts cannot be discovered.
        }
        if (user == null) {
            model.addAttribute("error", "Invalid credentials");
            return "auth/login";
        }
        request.changeSessionId(); // prevents session fixation
        request.getSession().removeAttribute("csrf");
        request.getSession().setAttribute("user", user);
        request.setAttribute("loginOk", true);
        return "redirect:/";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(HttpServletRequest request, Model model) {
        ConsumerBean consumer = new ConsumerBean();
        try {
            CrudController.bind(request, consumer);
            consumer.setId(null);
            gateway.registerConsumer(consumer);
        } catch (BusinessException | IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "auth/register";
        }
        return "redirect:/login";
    }

    private SessionUser authenticate(String role, String login, String password) {
        if (role.equals("ADMIN")) {
            AdminUserBean a = gateway.authenticateAdmin(login, password);
            return new SessionUser(role, a.getId(), null, null);
        }
        if (role.equals("PROVIDER")) {
            ProviderUserBean p = gateway.authenticateProviderUser(login, password);
            return p == null ? null : new SessionUser(role, p.getId(), p.getProviderId(), p.getBranchId());
        }
        ConsumerBean c = gateway.authenticateConsumer(login, password);
        return c == null ? null : new SessionUser("CONSUMER", c.getId(), null, null);
    }
}
