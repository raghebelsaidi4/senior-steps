package net.senior.rest.api.resource;

import net.senior.bll.SeniorBLGateway;
import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class AdminOrderResource extends BaseResource {
    @GET
    public List<OrderBean> findAll(@QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllOrders(lang);
    }
}
