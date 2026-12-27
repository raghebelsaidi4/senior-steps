package net.senior.rest.api.resource;

import net.senior.bll.SeniorBLGateway;
import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("areas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class AreaResource extends BaseResource {
    @GET
    @PermitAll
    public List<AreaBean> findAll(@QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllAreas(lang);
    }

    @GET
    @Path("{id}")
    @PermitAll
    public AreaBean find(@PathParam("id") Integer id, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAreaById(id, lang);
    }

    @POST
    public Response add(AreaBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addArea(body(bean), lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, AreaBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateArea(bean, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id) {
        GATEWAY.deleteArea(id);
    }
}
