package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("consumers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "CONSUMER"})
public class ConsumerResource extends BaseResource {
    @GET
    @RolesAllowed("ADMIN")
    public List<ConsumerBean> findAll() {
        return GATEWAY.findAllConsumers();
    }

    @GET
    @Path("{consumerId}")
    public ConsumerBean find(@PathParam("consumerId") Integer consumerId) {
        return GATEWAY.findConsumerById(consumerId);
    }

    @POST
    @PermitAll
    public Response register(ConsumerBean bean) {
        GATEWAY.registerConsumer(body(bean));
        return created();
    }

    @PUT
    @Path("{consumerId}")
    public void update(@PathParam("consumerId") Integer consumerId, ConsumerBean bean) {
        body(bean).setId(consumerId);
        GATEWAY.updateConsumerProfile(bean);
    }
}
