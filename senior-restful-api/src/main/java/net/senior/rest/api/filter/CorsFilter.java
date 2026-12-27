package net.senior.rest.api.filter;

import javax.ws.rs.container.*;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.ext.Provider;

@Provider
public class CorsFilter implements ContainerResponseFilter {
    @Override
    public void filter(ContainerRequestContext req, ContainerResponseContext resp) {
        String origin = System.getenv("CORS_ORIGIN");
        MultivaluedMap<String, Object> h = resp.getHeaders();
        h.add("X-Content-Type-Options", "nosniff");
        h.add("Cache-Control", "no-store");
        if (origin == null) return;
        h.add("Access-Control-Allow-Origin", origin);
        h.add("Access-Control-Allow-Headers", "Authorization, Content-Type");
        h.add("Access-Control-Allow-Methods", "GET, POST, PUT, PATCH, DELETE, OPTIONS");
    }
}
