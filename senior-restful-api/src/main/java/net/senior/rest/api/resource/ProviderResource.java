package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("providers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class ProviderResource extends BaseResource {
    @GET
    @PermitAll
    public List<ProviderBean> findAll(@QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllProviders(lang);
    }

    @GET
    @Path("{id}")
    @PermitAll
    public ProviderBean find(@PathParam("id") Integer id, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findProviderById(id, lang);
    }

    @POST
    public Response add(ProviderBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addProvider(body(bean), lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, ProviderBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateProvider(bean, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id) {
        GATEWAY.deleteProvider(id);
    }
}
