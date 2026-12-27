package net.senior.rest.api.security;

import net.senior.rest.api.dto.ApiError;
import java.lang.reflect.Method;
import java.util.Arrays;
import javax.annotation.security.*;
import javax.annotation.Priority;
import javax.ws.rs.Priorities;
import javax.ws.rs.container.*;
import javax.ws.rs.core.*;
import javax.ws.rs.ext.Provider;

@Provider
@Priority(Priorities.AUTHENTICATION)
public class AuthFilter implements ContainerRequestFilter {
    @Context
    private ResourceInfo resource;

    @Override
    public void filter(ContainerRequestContext ctx) {
        if ("OPTIONS".equals(ctx.getMethod())) return;
        Method method = resource.getResourceMethod();
        if (method.isAnnotationPresent(PermitAll.class)) return;

        String header = ctx.getHeaderString(HttpHeaders.AUTHORIZATION);
        AuthUser user = header != null && header.startsWith("Bearer ")
                ? TokenService.parse(header.substring(7)) : null;
        if (user == null) {
            abort(ctx, 401, "Authentication required");
            return;
        }
        RolesAllowed roles = method.getAnnotation(RolesAllowed.class);
        if (roles == null) roles = resource.getResourceClass().getAnnotation(RolesAllowed.class);
        if (roles == null || !Arrays.asList(roles.value()).contains(user.role)) {
            abort(ctx, 403, "Access denied");
            return;
        }
        MultivaluedMap<String, String> path = ctx.getUriInfo().getPathParameters();
        boolean owns = true;
        if (user.role.equals("PROVIDER")) {
            owns = matches(path, "providerId", user.providerId) && matches(path, "branchId", user.branchId);
        } else if (user.role.equals("CONSUMER")) {
            owns = matches(path, "consumerId", user.id);
        }
        if (!owns) abort(ctx, 403, "Access denied");
    }

    private boolean matches(MultivaluedMap<String, String> path, String name, Integer own) {
        String value = path.getFirst(name);
        return value == null || value.equals(String.valueOf(own));
    }

    private void abort(ContainerRequestContext ctx, int status, String message) {
        ctx.abortWith(Response.status(status).type(MediaType.APPLICATION_JSON)
                .entity(new ApiError(status, message)).build());
    }
}
