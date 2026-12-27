package net.senior.web.security;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.concurrent.*;

public class LoginRateLimitFilter implements Filter {
    private static final long WINDOW = 15 * 60 * 1000;
    private final ConcurrentHashMap<String, long[]> attempts = new ConcurrentHashMap<>();
    @Override public void init(FilterConfig config) { }
    @Override public void destroy() { }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        if (!req.getMethod().equals("POST")) {
            chain.doFilter(req, resp);
            return;
        }
        String ip = req.getRemoteAddr();
        long now = System.currentTimeMillis();
        long[] a = attempts.compute(ip, (k, v) -> v == null || now - v[1] > WINDOW ? new long[]{0, now} : v);
        synchronized (a) {
            if (a[0] >= 5) {
                resp.sendError(429, "Too many attempts");
                return;
            }
            a[0]++; // تحسب المحاولة قبل التنفيذ حتى لا تتخطاها الطلبات المتوازية
        }
        chain.doFilter(req, resp);
        if (req.getAttribute("loginOk") != null) attempts.remove(ip);
    }
}
