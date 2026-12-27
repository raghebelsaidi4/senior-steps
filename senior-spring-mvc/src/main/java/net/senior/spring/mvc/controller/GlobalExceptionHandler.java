package net.senior.spring.mvc.controller;

import net.senior.spring.bl.exception.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.apache.commons.logging.*;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Log LOG = LogFactory.getLog(GlobalExceptionHandler.class);

    @ExceptionHandler({BusinessException.class, ValidationException.class, ResourceNotFoundException.class,
            DuplicateResourceException.class, IllegalArgumentException.class,
            MethodArgumentTypeMismatchException.class})
    public String badRequest(Exception e, Model model, HttpServletResponse response) {
        response.setStatus(e instanceof ResourceNotFoundException ? 404 : 400);
        model.addAttribute("error",
                e instanceof MethodArgumentTypeMismatchException ? "Invalid input" : e.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String unexpected(Exception e, Model model, HttpServletResponse response) {
        LOG.error("Unhandled error", e);
        response.setStatus(500);
        model.addAttribute("error", "Something went wrong");
        return "error";
    }
}
