package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("providers/{providerId}/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "PROVIDER"})
public class CategoryResource extends BaseResource {
    @GET
    @PermitAll
    public List<CategoryBean> findAll(@PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllCategories(providerId, lang);
    }

    @GET
    @Path("{id}")
    @PermitAll
    public CategoryBean find(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findCategoryById(id, providerId, lang);
    }

    @POST
    public Response add(@PathParam("providerId") Integer providerId, CategoryBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addCategory(body(bean), providerId, lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, CategoryBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateCategory(bean, providerId, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId) {
        GATEWAY.deleteCategory(id, providerId);
    }
}
