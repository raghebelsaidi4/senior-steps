package net.senior.rest.api.resource;

import net.senior.bll.SeniorBLGateway;
import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("providers/{providerId}/branches")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "PROVIDER"})
public class BranchResource extends BaseResource {
    @GET
    @PermitAll
    public List<BranchBean> findAll(@PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllBranches(providerId, lang);
    }

    @GET
    @Path("{id}")
    @PermitAll
    public BranchBean find(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findBranchById(id, providerId, lang);
    }

    @POST
    public Response add(@PathParam("providerId") Integer providerId, BranchBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addBranch(body(bean), providerId, lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, BranchBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateBranch(bean, providerId, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId) {
        GATEWAY.deleteBranch(id, providerId);
    }
}
