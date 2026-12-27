package net.senior.web.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class GlobalExceptionHandlerFilter implements Filter {
    @Override public void init(FilterConfig config) { }
    @Override public void destroy() { }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException {
        try {
            chain.doFilter(req, resp);
        } catch (Exception e) {
            req.getServletContext().log("Unhandled error", e);
            if (!resp.isCommitted()) ((HttpServletResponse) resp).sendError(500);
        }
    }
}
