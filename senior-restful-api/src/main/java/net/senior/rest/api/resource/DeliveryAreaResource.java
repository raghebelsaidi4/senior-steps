package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("providers/{providerId}/deliveryAreas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "PROVIDER"})
public class DeliveryAreaResource extends BaseResource {
    @GET
    @PermitAll
    public List<DeliveryAreaBean> findAll(@PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllDeliveryAreas(providerId, lang);
    }

    @GET
    @Path("{id}")
    @PermitAll
    public DeliveryAreaBean find(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findDeliveryAreaById(id, providerId, lang);
    }

    @POST
    public Response add(@PathParam("providerId") Integer providerId, DeliveryAreaBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addDeliveryArea(body(bean), providerId, lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, DeliveryAreaBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateDeliveryArea(bean, providerId, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId) {
        GATEWAY.deleteDeliveryArea(id, providerId);
    }
}
