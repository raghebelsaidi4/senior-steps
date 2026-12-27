package net.senior.spring.mvc.security;

import jakarta.servlet.http.*;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.concurrent.ConcurrentHashMap;

public class LoginRateLimitInterceptor implements HandlerInterceptor {
    private static final long WINDOW = 15 * 60 * 1000;
    private final ConcurrentHashMap<String, long[]> attempts = new ConcurrentHashMap<>();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        if (!request.getMethod().equals("POST")) return true;
        long now = System.currentTimeMillis();
        long[] attempt = attempts.compute(request.getRemoteAddr(), (ip, v) -> {
            long[] a = v == null || now - v[1] > WINDOW ? new long[]{0, now} : v;
            a[0]++;
            return a;
        });
        if (attempt[0] > 5) {
            response.sendError(429, "Too many attempts");
            return false;
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                Exception ex) {
        if (request.getAttribute("loginOk") != null) attempts.remove(request.getRemoteAddr());
    }
}
