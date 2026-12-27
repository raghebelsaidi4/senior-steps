package net.senior.spring.mvc.security;

import jakarta.servlet.http.*;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.UUID;

public class CsrfInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        HttpSession session = request.getSession();
        synchronized (session) {
            if (session.getAttribute("csrf") == null) session.setAttribute("csrf", UUID.randomUUID().toString());
        }
        if (request.getMethod().equals("POST")
                && !session.getAttribute("csrf").equals(request.getParameter("csrf"))) {
            response.sendError(403);
            return false;
        }
        return true;
    }
}
