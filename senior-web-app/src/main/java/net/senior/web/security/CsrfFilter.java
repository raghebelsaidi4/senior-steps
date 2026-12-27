package net.senior.web.security;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.UUID;

public class CsrfFilter implements Filter {
    @Override public void init(FilterConfig config) { }
    @Override public void destroy() { }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();
        synchronized (session) {
            if (session.getAttribute("csrf") == null) session.setAttribute("csrf", UUID.randomUUID().toString());
        }
        String method = req.getMethod();
        if (!method.equals("GET") && !method.equals("HEAD")
                && !session.getAttribute("csrf").equals(req.getParameter("csrf"))) {
            resp.sendError(403);
            return;
        }
        chain.doFilter(req, resp);
    }
}
