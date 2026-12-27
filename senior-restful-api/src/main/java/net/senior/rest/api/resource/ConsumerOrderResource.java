package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("consumers/{consumerId}/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "CONSUMER"})
public class ConsumerOrderResource extends BaseResource {
    @GET
    public List<OrderBean> findAll(@PathParam("consumerId") Integer consumerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findOrdersByConsumer(consumerId, lang);
    }

    @GET
    @Path("{id}")
    public OrderBean find(@PathParam("id") Integer id, @PathParam("consumerId") Integer consumerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findOrderByIdForConsumer(id, consumerId, lang);
    }

    @POST
    public Response create(@PathParam("consumerId") Integer consumerId, OrderBean order, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.createOrder(body(order), consumerId, lang);
        return created();
    }

    @POST
    @Path("{id}/cancel")
    public void cancel(@PathParam("id") Integer id, @PathParam("consumerId") Integer consumerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.cancelOrderByConsumer(id, consumerId, lang);
    }
}
