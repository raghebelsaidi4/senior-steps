package net.senior.rest.api.resource;

import net.senior.bll.SeniorBLGateway;
import net.senior.common.bean.*;
import java.util.List;
import javax.annotation.security.*;
import javax.ws.rs.*;
import javax.ws.rs.core.*;

public abstract class BaseResource {
    protected static final SeniorBLGateway GATEWAY = new SeniorBLGateway();

    protected static <T> T body(T value) {
        if (value == null) throw new BadRequestException("Request body is required");
        return value;
    }

    protected static Response created() {
        return Response.status(Response.Status.CREATED).build();
    }
}
