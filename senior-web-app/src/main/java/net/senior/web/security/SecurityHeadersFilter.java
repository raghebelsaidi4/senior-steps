package net.senior.web.security;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class SecurityHeadersFilter implements Filter {
    @Override public void init(FilterConfig config) { }
    @Override public void destroy() { }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        req.setCharacterEncoding("UTF-8");
        resp.setHeader("X-Content-Type-Options", "nosniff");
        resp.setHeader("X-Frame-Options", "DENY");
        resp.setHeader("Referrer-Policy", "same-origin");
        resp.setHeader("Content-Security-Policy",
                "default-src 'self'; script-src 'self' 'unsafe-inline'; frame-ancestors 'none'");
        resp.setHeader("Cache-Control", "no-store");
        if (req.isSecure()) resp.setHeader("Strict-Transport-Security", "max-age=31536000");
        chain.doFilter(req, resp);
    }
}
