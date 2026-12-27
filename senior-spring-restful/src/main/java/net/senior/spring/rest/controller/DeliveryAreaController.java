package net.senior.spring.rest.controller;

import net.senior.common.bean.DeliveryAreaBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/providers/{providerId}/deliveryAreas")
@RequireRoles({"ADMIN", "PROVIDER"})
public class DeliveryAreaController {
    private final SeniorBLGateway gateway;
    public DeliveryAreaController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @PublicAccess
    public List<DeliveryAreaBean> findAll(@PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findAllDeliveryAreas(providerId, lang); }

    @GetMapping("/{id}") @PublicAccess
    public DeliveryAreaBean find(@PathVariable Integer id, @PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findDeliveryAreaById(id, providerId, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public DeliveryAreaBean add(@PathVariable Integer providerId, @RequestBody DeliveryAreaBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addDeliveryArea(bean, providerId, lang); }

    @PutMapping("/{id}")
    public DeliveryAreaBean update(@PathVariable Integer id, @PathVariable Integer providerId, @RequestBody DeliveryAreaBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateDeliveryArea(bean, providerId, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id, @PathVariable Integer providerId) { gateway.deleteDeliveryArea(id, providerId); }
}
