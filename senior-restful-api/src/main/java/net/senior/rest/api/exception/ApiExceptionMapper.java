package net.senior.rest.api.exception;

import net.senior.bll.exception.*;
import net.senior.rest.api.dto.ApiError;
import java.util.logging.*;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.*;
import javax.ws.rs.ext.*;

@Provider
public class ApiExceptionMapper implements ExceptionMapper<Exception> {
    private static final Logger LOG = Logger.getLogger(ApiExceptionMapper.class.getName());

    @Override
    public Response toResponse(Exception e) {
        int status = 500;
        if (e instanceof WebApplicationException) status = ((WebApplicationException) e).getResponse().getStatus();
        else if (e instanceof ResourceNotFoundException) status = 404;
        else if (e instanceof DuplicateResourceException) status = 409;
        else if (e instanceof ValidationException || e instanceof IllegalArgumentException) status = 400;
        else if (e instanceof BusinessException) status = 422;

        String message = e.getMessage();
        if (status == 500) {
            LOG.log(Level.SEVERE, "Unhandled error", e);
            message = "Internal server error";
        }
        return Response.status(status).type(MediaType.APPLICATION_JSON)
                .entity(new ApiError(status, message)).build();
    }
}
