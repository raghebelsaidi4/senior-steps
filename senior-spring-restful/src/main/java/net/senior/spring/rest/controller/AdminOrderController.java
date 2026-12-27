package net.senior.spring.rest.controller;

import net.senior.common.bean.OrderBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequireRoles("ADMIN")
public class AdminOrderController {
    private final SeniorBLGateway gateway;
    public AdminOrderController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping
    public List<OrderBean> findAll(@RequestParam(defaultValue = "en") String lang) { return gateway.findAllOrders(lang); }
}
