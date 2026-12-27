package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("providers/{providerId}/providerUsers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "PROVIDER"})
public class ProviderUserResource extends BaseResource {
    @GET
    public List<ProviderUserBean> findAll(@PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllProviderUsers(providerId, lang);
    }

    @GET
    @Path("{id}")
    public ProviderUserBean find(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findProviderUserById(id, providerId, lang);
    }

    @POST
    public Response add(@PathParam("providerId") Integer providerId, ProviderUserBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addProviderUser(body(bean), providerId, lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, ProviderUserBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateProviderUser(bean, providerId, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId) {
        GATEWAY.deleteProviderUser(id, providerId);
    }
}
