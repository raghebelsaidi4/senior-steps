package net.senior.web.security;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class AuthorizationFilter implements Filter {
    private static final List<String> COMMON = Arrays.asList("/", "/index.jsp", "/login", "/logout", "/register", "/style.css");
    private static final List<String> PROVIDER = Arrays.asList(
            "/branches", "/deliveryAreas", "/categories", "/products", "/providerUsers", "/orders");
    private static final List<String> CONSUMER = Arrays.asList("/addresses", "/orders");
    @Override public void init(FilterConfig config) { }
    @Override public void destroy() { }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getServletPath();
        HttpSession session = req.getSession(false);
        AuthUser user = session == null ? null : (AuthUser) session.getAttribute("user");
        if (user == null || COMMON.contains(path) || user.getRole().equals("ADMIN")) {
            chain.doFilter(req, resp);
            return;
        }
        String action = String.valueOf(req.getParameter("action"));
        Map<String, String> fixed = new HashMap<>();
        boolean allowed;
        if (user.getRole().equals("PROVIDER")) {
            allowed = PROVIDER.contains(path)
                    && !(path.equals("/orders") && (action.equals("new") || action.equals("create") || action.equals("cancel")));
            fixed.put("providerId", String.valueOf(user.getProviderId()));
            fixed.put("consumerId", null);
            if (path.equals("/orders")) fixed.put("branchId", String.valueOf(user.getBranchId()));
        } else {
            allowed = CONSUMER.contains(path) && !action.equals("status");
            fixed.put("consumerId", String.valueOf(user.getId()));
            fixed.put("providerId", null);
        }
        if (!allowed) {
            resp.sendError(403);
            return;
        }

        chain.doFilter(new HttpServletRequestWrapper(req) {
            @Override public String getParameter(String name) {
                return fixed.containsKey(name) ? fixed.get(name) : super.getParameter(name);
            }
        }, resp);
    }
}
