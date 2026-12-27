package net.senior.rest.api.security;

import net.senior.rest.api.dto.ApiError;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Arrays;
import java.util.Map;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    public static final String AUTH_USER_ATTRIBUTE = AuthUser.class.getName();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) return true;
        if (!(handler instanceof HandlerMethod method)) return true;
        if (AnnotatedElementUtils.hasAnnotation(method.getMethod(), PublicAccess.class)) return true;

        RequireRoles rules = AnnotatedElementUtils.findMergedAnnotation(method.getMethod(), RequireRoles.class);
        if (rules == null) {
            rules = AnnotatedElementUtils.findMergedAnnotation(method.getBeanType(), RequireRoles.class);
        }

        AuthUser user = readUser(request);
        if (user == null) {
            writeError(response, 401, "Authentication required");
            return false;
        }
        if (rules == null || Arrays.stream(rules.value()).noneMatch(user.role()::equals)) {
            writeError(response, 403, "Access denied");
            return false;
        }

        Object variablesObject = request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);
        if (variablesObject instanceof Map<?, ?> variables && !ownsRequestedResource(user, variables)) {
            writeError(response, 403, "Access denied");
            return false;
        }
        request.setAttribute(AUTH_USER_ATTRIBUTE, user);
        return true;
    }

    private AuthUser readUser(HttpServletRequest request) {
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (header == null || !header.startsWith("Bearer ")) return null;
        return TokenService.parse(header.substring(7).trim());
    }

    private boolean ownsRequestedResource(AuthUser user, Map<?, ?> variables) {
        if ("PROVIDER".equals(user.role())) {
            return matches(variables, "providerId", user.providerId())
                    && matches(variables, "branchId", user.branchId());
        }
        if ("CONSUMER".equals(user.role())) {
            return matches(variables, "consumerId", user.id());
        }
        return true;
    }

    private boolean matches(Map<?, ?> variables, String key, Integer ownId) {
        Object value = variables.get(key);
        return value == null || (ownId != null && value.toString().equals(ownId.toString()));
    }

    private void writeError(HttpServletResponse response, int status, String message) throws Exception {
        response.setStatus(status);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write("{\"status\":" + status + ",\"message\":\"" + message + "\"}");
    }
}
