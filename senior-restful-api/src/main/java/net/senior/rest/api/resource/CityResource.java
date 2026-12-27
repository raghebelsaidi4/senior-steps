package net.senior.rest.api.resource;

import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("cities")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class CityResource extends BaseResource {
    @GET
    @PermitAll
    public List<CityBean> findAll(@QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findAllCities(lang);
    }

    @GET
    @Path("{id}")
    @PermitAll
    public CityBean find(@PathParam("id") Integer id, @QueryParam("lang") @DefaultValue("en") String lang) {
        return GATEWAY.findCityById(id, lang);
    }

    @POST
    public Response add(CityBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        GATEWAY.addCity(body(bean), lang);
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, CityBean bean, @QueryParam("lang") @DefaultValue("en") String lang) {
        body(bean).setId(id);
        GATEWAY.updateCity(bean, lang);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id) {
        GATEWAY.deleteCity(id);
    }
}
