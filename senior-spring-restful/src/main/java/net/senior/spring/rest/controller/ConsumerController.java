package net.senior.spring.rest.controller;

import net.senior.common.bean.ConsumerBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/consumers")
@RequireRoles({"ADMIN", "CONSUMER"})
public class ConsumerController {
    private final SeniorBLGateway gateway;
    public ConsumerController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @RequireRoles("ADMIN")
    public List<ConsumerBean> findAll() { return gateway.findAllConsumers(); }

    @GetMapping("/{consumerId}")
    public ConsumerBean find(@PathVariable Integer consumerId) { return gateway.findConsumerById(consumerId); }

    @PostMapping @PublicAccess @ResponseStatus(HttpStatus.CREATED)
    public ConsumerBean register(@RequestBody ConsumerBean bean) { return gateway.registerConsumer(bean); }

    @PutMapping("/{consumerId}")
    public ConsumerBean update(@PathVariable Integer consumerId, @RequestBody ConsumerBean bean) {
        bean.setId(consumerId); return gateway.updateConsumerProfile(bean);
    }
}
