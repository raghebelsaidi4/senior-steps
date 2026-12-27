package net.senior.web;

import net.senior.bll.SeniorBLGateway;
import net.senior.bll.exception.BusinessException;
import net.senior.common.bean.OrderBean;
import net.senior.common.bean.OrderItemBean;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/** العميل: إنشاء وإلغاء. مقدم الخدمة: تغيير الحالة. لا يوجد حذف للطلبات. */
@WebServlet("/orders")
public class OrderServlet extends HttpServlet {
    private final SeniorBLGateway gateway = new SeniorBLGateway();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String page = "list";
        try {
            String lang = BaseCrudServlet.lang(req);
            String action = req.getParameter("action");
            Integer consumerId = number(req, "consumerId");
            Integer providerId = number(req, "providerId");
            if ("new".equals(action)) {
                page = "form";
            } else if ("view".equals(action)) {
                page = "view";
                Integer id = number(req, "id");
                req.setAttribute("order", consumerId != null
                        ? gateway.findOrderByIdForConsumer(id, consumerId, lang)
                        : gateway.findOrderByIdForProvider(id, providerId, lang));
            } else if (consumerId != null) {
                req.setAttribute("items", gateway.findOrdersByConsumer(consumerId, lang));
            } else if (providerId != null) {
                req.setAttribute("items", gateway.findOrdersByBranch(number(req, "branchId"), providerId, lang));
            } else {
                req.setAttribute("items", gateway.findAllOrders(lang));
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
        try {
            String lang = BaseCrudServlet.lang(req);
            String action = req.getParameter("action");
            Integer consumerId = number(req, "consumerId");
            Integer providerId = number(req, "providerId");
            if ("create".equals(action)) {
                OrderBean order = new OrderBean();
                BaseCrudServlet.bind(req, order);
                String[] products = req.getParameterValues("productId");
                String[] quantities = req.getParameterValues("quantity");
                for (int i = 0; i < products.length; i++) {
                    if (products[i].isEmpty()) continue;
                    OrderItemBean item = new OrderItemBean();
                    item.setProductId(Integer.valueOf(products[i]));
                    item.setQuantity(Integer.valueOf(quantities[i]));
                    order.getItems().add(item);
                }
                gateway.createOrder(order, consumerId, lang);
            } else if ("cancel".equals(action)) {
                gateway.cancelOrderByConsumer(number(req, "id"), consumerId, lang);
            } else if ("status".equals(action)) {
                gateway.updateOrderStatusByProvider(number(req, "id"), providerId, req.getParameter("status"), lang);
            }
            String query = consumerId != null ? "?consumerId=" + consumerId
                    : "?providerId=" + providerId + "&branchId=" + number(req, "branchId");
            resp.sendRedirect(req.getContextPath() + "/orders" + query);
        } catch (BusinessException | IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            show(req, resp, "list");
        }
    }

    private Integer number(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v == null || v.isEmpty() ? null : Integer.valueOf(v);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp, String page) throws ServletException, IOException {
        BaseCrudServlet.csrf(req);
        req.getRequestDispatcher("/WEB-INF/views/orders/" + page + ".jsp").forward(req, resp);
    }
}
