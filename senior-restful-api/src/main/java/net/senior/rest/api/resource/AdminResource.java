package net.senior.rest.api.resource;

import net.senior.bll.SeniorBLGateway;
import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

@Path("admins")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("ADMIN")
public class AdminResource extends BaseResource {
    @GET
    public List<AdminUserBean> findAll() {
        return GATEWAY.findAllAdmins();
    }

    @GET
    @Path("{id}")
    public AdminUserBean find(@PathParam("id") Integer id) {
        return GATEWAY.findAdminById(id);
    }

    @POST
    public Response add(AdminUserBean bean) {
        GATEWAY.addAdmin(body(bean));
        return created();
    }

    @PUT
    @Path("{id}")
    public void update(@PathParam("id") Integer id, AdminUserBean bean) {
        body(bean).setId(id);
        GATEWAY.updateAdmin(bean);
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Integer id) {
        GATEWAY.deleteAdmin(id);
    }
}
