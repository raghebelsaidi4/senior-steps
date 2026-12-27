package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("consumers/{consumerId}/addresses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "CONSUMER"})
public class AddressResource extends BaseResource {
    @GET
    public List<AddressBean> findAll(@PathParam("consumerId") Integer consumerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllAddresses(consumerId, lang);
    }

    @GET
    @Path("{id}")
    public AddressBean find(@PathParam("id") Integer id, @PathParam("consumerId") Integer consumerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAddressById(id, consumerId, lang);
    }

    @POST
    public Response add(@PathParam("consumerId") Integer consumerId, AddressBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addAddress(body(bean), consumerId, lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, @PathParam("consumerId") Integer consumerId, AddressBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateAddress(bean, consumerId, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id, @PathParam("consumerId") Integer consumerId) {
        GATEWAY.deleteAddress(id, consumerId);
    }
}
