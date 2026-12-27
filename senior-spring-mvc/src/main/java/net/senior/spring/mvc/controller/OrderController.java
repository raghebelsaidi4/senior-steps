package net.senior.spring.mvc.controller;

import net.senior.spring.bl.SeniorBLGateway;
import net.senior.spring.bl.exception.BusinessException;
import net.senior.common.bean.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

/** Consumers create and cancel orders, providers change their status. */
@Controller
@RequestMapping("/orders")
public class OrderController {
    private final SeniorBLGateway gateway;

    public OrderController(SeniorBLGateway gateway) {
        this.gateway = gateway;
    }

    @GetMapping
    public String show(@RequestParam(name = "action", defaultValue = "list") String action,
                       @RequestParam(name = "id", required = false) Integer id,
                       HttpServletRequest request, Model model) {
        Integer consumerId = (Integer) request.getAttribute("consumerId");
        Integer providerId = (Integer) request.getAttribute("providerId");
        Integer branchId = (Integer) request.getAttribute("branchId");
        if (action.equals("new")) return "orders/form";
        if (action.equals("view")) {
            model.addAttribute("order", consumerId != null
                    ? gateway.findOrderByIdForConsumer(id, consumerId, "en")
                    : gateway.findOrderByIdForProvider(id, providerId, "en"));
            return "orders/view";
        }
        if (consumerId != null) model.addAttribute("items", gateway.findOrdersByConsumer(consumerId, "en"));
        else if (providerId != null) model.addAttribute("items", gateway.findOrdersByBranch(branchId, providerId, "en"));
        else model.addAttribute("items", gateway.findAllOrders("en"));
        return "orders/list";
    }

    @PostMapping
    public String submit(@RequestParam("action") String action,
                         @RequestParam(name = "id", required = false) Integer id,
                         HttpServletRequest request, Model model) {
        Integer consumerId = (Integer) request.getAttribute("consumerId");
        Integer providerId = (Integer) request.getAttribute("providerId");
        try {
            if (action.equals("create")) {
                OrderBean order = new OrderBean();
                CrudController.bind(request, order);
                String[] products = request.getParameterValues("productId");
                String[] quantities = request.getParameterValues("quantity");
                for (int i = 0; i < products.length; i++) {
                    if (products[i].isEmpty()) continue;
                    OrderItemBean item = new OrderItemBean();
                    item.setProductId(Integer.valueOf(products[i]));
                    item.setQuantity(Integer.valueOf(quantities[i]));
                    order.getItems().add(item);
                }
                gateway.createOrder(order, consumerId, "en");
            } else if (action.equals("cancel")) {
                gateway.cancelOrderByConsumer(id, consumerId, "en");
            } else if (action.equals("status")) {
                gateway.updateOrderStatusByProvider(id, providerId, request.getParameter("status"), "en");
            }
        } catch (BusinessException | IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "orders/list";
        }
        return "redirect:/orders" + (consumerId != null ? "?consumerId=" + consumerId
                : "?providerId=" + providerId + "&branchId=" + request.getAttribute("branchId"));
    }
}
