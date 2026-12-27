package net.senior.spring.rest.controller;

import net.senior.common.bean.OrderBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/providers/{providerId}")
@RequireRoles({"ADMIN", "PROVIDER"})
public class ProviderOrderController {
    private final SeniorBLGateway gateway;
    public ProviderOrderController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping("/branchOrders/{branchId}")
    public List<OrderBean> findByBranch(@PathVariable Integer branchId, @PathVariable Integer providerId,
                                        @RequestParam(defaultValue = "en") String lang) {
        return gateway.findOrdersByBranch(branchId, providerId, lang);
    }

    @GetMapping("/orders/{id}")
    public OrderBean find(@PathVariable Integer id, @PathVariable Integer providerId,
                          @RequestParam(defaultValue = "en") String lang) {
        return gateway.findOrderByIdForProvider(id, providerId, lang);
    }

    @PutMapping("/orders/{id}/status") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateStatus(@PathVariable Integer id, @PathVariable Integer providerId,
                             @RequestParam("value") String status,
                             @RequestParam(defaultValue = "en") String lang) {
        gateway.updateOrderStatusByProvider(id, providerId, status, lang);
    }
}
