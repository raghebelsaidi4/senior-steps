package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("providers/{providerId}")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "PROVIDER"})
public class ProviderOrderResource extends BaseResource {
    @GET
    @Path("branchOrders/{branchId}")
    public List<OrderBean> findByBranch(@PathParam("branchId") Integer branchId,
            @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findOrdersByBranch(branchId, providerId, lang);
    }

    @GET
    @Path("orders/{id}")
    public OrderBean find(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findOrderByIdForProvider(id, providerId, lang);
    }

    @PUT
    @Path("orders/{id}/status")
    public void updateStatus(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId,
            @QueryParam("value") String status, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.updateOrderStatusByProvider(id, providerId, status, lang);
    }
}
