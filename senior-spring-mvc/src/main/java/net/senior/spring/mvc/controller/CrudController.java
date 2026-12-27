package net.senior.spring.mvc.controller;

import net.senior.spring.bl.SeniorBLGateway;
import net.senior.spring.bl.exception.BusinessException;
import net.senior.common.bean.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import java.sql.Time;
import java.util.List;
import java.beans.PropertyEditorSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.web.bind.ServletRequestDataBinder;

/** Shared list / new / edit / save / delete logic. */
public abstract class CrudController<T> {
    @Autowired
    protected SeniorBLGateway gateway;
    private final String view;
    private final String owner; // providerId, consumerId or null

    protected CrudController(String view, String owner) {
        this.view = view;
        this.owner = owner;
    }

    protected abstract T newBean();
    protected abstract List<T> list(Integer ownerId, String lang);
    protected abstract T find(Integer id, Integer ownerId, String lang);
    protected abstract void save(T bean, boolean isNew, Integer ownerId, String lang);
    protected void delete(Integer id, Integer ownerId) { throw new UnsupportedOperationException(); }
    protected void other(String action, Integer id, Integer ownerId, String lang) { }

    @GetMapping
    public String show(@RequestParam(name = "action", defaultValue = "list") String action,
                       @RequestParam(name = "id", required = false) Integer id,
                       HttpServletRequest request, Model model) {
        Integer ownerId = ownerId(request);
        if (action.equals("new")) {
            model.addAttribute("item", newBean());
        } else if (action.equals("edit")) {
            model.addAttribute("item", find(id, ownerId, "en"));
        } else {
            model.addAttribute("items", list(ownerId, "en"));
            return view + "/list";
        }
        return view + "/form";
    }

    @PostMapping
    public String submit(@RequestParam("action") String action,
                         @RequestParam(name = "id", required = false) Integer id,
                         HttpServletRequest request, Model model) {
        Integer ownerId = ownerId(request);
        T bean = newBean();
        try {
            if (action.equals("save")) {
                bind(request, bean);
                save(bean, id == null, ownerId, "en");
            } else if (action.equals("delete")) {
                delete(id, ownerId);
            } else {
                other(action, id, ownerId, "en");
            }
        } catch (BusinessException | IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            if (action.equals("save")) {
                model.addAttribute("item", bean);
                return view + "/form";
            }
            model.addAttribute("items", list(ownerId, "en"));
            return view + "/list";
        }
        return "redirect:/" + view + (owner == null ? "" : "?" + owner + "=" + ownerId);
    }

    private Integer ownerId(HttpServletRequest request) {
        if (owner == null) return null;
        Integer value = (Integer) request.getAttribute(owner); // set by AuthInterceptor
        if (value == null) throw new IllegalArgumentException(owner + " is required");
        return value;
    }

    static void bind(HttpServletRequest request, Object bean) {
        ServletRequestDataBinder binder = new ServletRequestDataBinder(bean);
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
        binder.registerCustomEditor(Time.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String v) {
                setValue(v == null || v.isEmpty() ? null : Time.valueOf(v.length() == 5 ? v + ":00" : v));
            }
        });
        binder.bind(request);
        if (binder.getBindingResult().hasErrors()) throw new IllegalArgumentException("Invalid input");
    }
}
