package net.senior.spring.mvc.security;

import jakarta.servlet.http.*;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.Set;

public class AuthInterceptor implements HandlerInterceptor {
    private static final Set<String> PUBLIC = Set.of("/login", "/register");
    private static final Set<String> PROVIDER = Set.of("/", "/logout", "/branches", "/deliveryAreas",
            "/categories", "/products", "/providerUsers", "/orders");
    private static final Set<String> CONSUMER = Set.of("/", "/logout", "/addresses", "/orders");

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String path = request.getRequestURI().substring(request.getContextPath().length());
        if (PUBLIC.contains(path)) return true;
        HttpSession session = request.getSession(false);
        SessionUser user = session == null ? null : (SessionUser) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        String action = String.valueOf(request.getParameter("action"));
        Integer providerId = null, consumerId = null, branchId = null;
        boolean allowed = true;
        switch (user.getRole()) {
            case "ADMIN" -> {
                providerId = number(request, "providerId");
                consumerId = number(request, "consumerId");
                branchId = number(request, "branchId");
            }
            case "PROVIDER" -> {
                allowed = PROVIDER.contains(path)
                        && !(path.equals("/orders") && Set.of("new", "create", "cancel").contains(action));
                providerId = user.getProviderId();
                branchId = user.getBranchId();
            }
            case "CONSUMER" -> {
                allowed = CONSUMER.contains(path) && !action.equals("status");
                consumerId = user.getId();
            }
            default -> allowed = false;
        }
        if (!allowed) {
            response.sendError(403);
            return false;
        }
        request.setAttribute("providerId", providerId);
        request.setAttribute("consumerId", consumerId);
        request.setAttribute("branchId", branchId);
        return true;
    }

    private Integer number(HttpServletRequest request, String name) {
        String v = request.getParameter(name);
        return v == null || !v.matches("\\d{1,9}") ? null : Integer.valueOf(v);
    }
}
