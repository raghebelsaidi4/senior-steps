package net.senior.spring.rest.controller;

import net.senior.common.bean.OrderBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/consumers/{consumerId}/orders")
@RequireRoles({"ADMIN", "CONSUMER"})
public class ConsumerOrderController {
    private final SeniorBLGateway gateway;
    public ConsumerOrderController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping
    public List<OrderBean> findAll(@PathVariable Integer consumerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findOrdersByConsumer(consumerId, lang); }

    @GetMapping("/{id}")
    public OrderBean find(@PathVariable Integer id, @PathVariable Integer consumerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findOrderByIdForConsumer(id, consumerId, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrderBean create(@PathVariable Integer consumerId, @RequestBody OrderBean order, @RequestParam(defaultValue = "en") String lang) { return gateway.createOrder(order, consumerId, lang); }

    @PostMapping("/{id}/cancel") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@PathVariable Integer id, @PathVariable Integer consumerId, @RequestParam(defaultValue = "en") String lang) { gateway.cancelOrderByConsumer(id, consumerId, lang); }
}
