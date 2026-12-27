package net.senior.web;

import net.senior.bll.SeniorBLGateway;
import net.senior.bll.exception.BusinessException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.beans.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Time;
import java.util.List;
import java.util.UUID;

/** المنطق المشترك: list / new / edit / save / delete */
public abstract class BaseCrudServlet<T> extends HttpServlet {
    protected final SeniorBLGateway gateway = new SeniorBLGateway();
    private final String view;
    private final String owner; // providerId أو consumerId أو null

    protected BaseCrudServlet(String view, String owner) { this.view = view; this.owner = owner; }

    protected abstract T newBean();
    protected abstract List<T> list(Integer ownerId, String lang);
    protected abstract T find(Integer id, Integer ownerId, String lang);
    protected abstract void save(T bean, boolean isNew, Integer ownerId, String lang);
    protected void delete(Integer id, Integer ownerId) { throw new UnsupportedOperationException(); }
    protected void other(String action, Integer id, Integer ownerId, String lang) { }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String page = "list";
        try {
            Integer ownerId = ownerId(req);
            String lang = lang(req);
            String action = req.getParameter("action");
            if ("new".equals(action)) {
                page = "form";
                req.setAttribute("item", newBean());
            } else if ("edit".equals(action)) {
                page = "form";
                req.setAttribute("item", find(Integer.valueOf(req.getParameter("id")), ownerId, lang));
            } else {
                req.setAttribute("items", list(ownerId, lang));
            }
        } catch (BusinessException | IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            page = "list";
        }
        show(req, resp, page);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if (!req.getSession().getAttribute("csrf").equals(req.getParameter("csrf"))) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        T bean = newBean();
        try {
            Integer ownerId = ownerId(req);
            String action = req.getParameter("action");
            String id = req.getParameter("id");
            if ("save".equals(action)) {
                bind(req, bean);
                save(bean, id == null || id.isEmpty(), ownerId, lang(req));
            } else if ("delete".equals(action)) {
                delete(Integer.valueOf(id), ownerId);
            } else {
                other(action, Integer.valueOf(id), ownerId, lang(req));
            }
            resp.sendRedirect(req.getContextPath() + req.getServletPath()
                    + (owner == null ? "" : "?" + owner + "=" + ownerId));
        } catch (BusinessException | IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("item", bean);
            show(req, resp, "save".equals(req.getParameter("action")) ? "form" : "list");
        }
    }

    private void show(HttpServletRequest req, HttpServletResponse resp, String page) throws ServletException, IOException {
        csrf(req);
        req.getRequestDispatcher("/WEB-INF/views/" + view + "/" + page + ".jsp").forward(req, resp);
    }

    static void csrf(HttpServletRequest req) {
        HttpSession s = req.getSession();
        if (s.getAttribute("csrf") == null) s.setAttribute("csrf", UUID.randomUUID().toString());
    }

    private Integer ownerId(HttpServletRequest req) {
        if (owner == null) return null;
        String v = req.getParameter(owner);
        if (v == null || v.isEmpty()) throw new IllegalArgumentException(owner + " is required");
        return Integer.valueOf(v);
    }

    static String lang(HttpServletRequest req) {
        return "en".equals(req.getParameter("lang")) ? "en" : "ar";
    }

    /** ينقل قيم الفورم إلى الـ bean حسب نوع كل property */
    static void bind(HttpServletRequest req, Object bean) {
        try {
            for (PropertyDescriptor p : Introspector.getBeanInfo(bean.getClass()).getPropertyDescriptors()) {
                String v = req.getParameter(p.getName());
                if (p.getWriteMethod() == null || v == null || v.trim().isEmpty()) continue;
                v = v.trim();
                Class<?> t = p.getPropertyType();
                Object value = v;
                if (t == Integer.class) value = Integer.valueOf(v);
                else if (t == Float.class) value = Float.valueOf(v);
                else if (t == BigDecimal.class) value = new BigDecimal(v);
                else if (t == Boolean.class) value = Boolean.valueOf(v);
                else if (t == Time.class) value = Time.valueOf(v.length() == 5 ? v + ":00" : v);
                else if (t != String.class) continue;
                p.getWriteMethod().invoke(bean, value);
            }
        } catch (ReflectiveOperationException | IntrospectionException e) {
            throw new IllegalStateException(e);
        }
    }
}
