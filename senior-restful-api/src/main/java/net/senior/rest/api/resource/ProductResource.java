package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("providers/{providerId}/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"ADMIN", "PROVIDER"})
public class ProductResource extends BaseResource {
    @GET
    @PermitAll
    public List<ProductBean> findAll(@PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllProducts(providerId, lang);
    }

    @GET
    @Path("{id}")
    @PermitAll
    public ProductBean find(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findProductById(id, providerId, lang);
    }

    @POST
    public Response add(@PathParam("providerId") Integer providerId, ProductBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addProduct(body(bean), providerId, lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, ProductBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateProduct(bean, providerId, lang);
    }

    @PATCH
    @Path("{id}/activate")
    public void activate(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.activateProduct(id, providerId, lang);
    }

    @PATCH
    @Path("{id}/deactivate")
    public void deactivate(@PathParam("id") Integer id, @PathParam("providerId") Integer providerId, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.deactivateProduct(id, providerId, lang);
    }
}
