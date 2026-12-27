package net.senior.spring.rest.controller;

import net.senior.common.bean.AddressBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/consumers/{consumerId}/addresses")
@RequireRoles({"ADMIN", "CONSUMER"})
public class AddressController {
    private final SeniorBLGateway gateway;
    public AddressController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping
    public List<AddressBean> findAll(@PathVariable Integer consumerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findAllAddresses(consumerId, lang); }

    @GetMapping("/{id}")
    public AddressBean find(@PathVariable Integer id, @PathVariable Integer consumerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findAddressById(id, consumerId, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AddressBean add(@PathVariable Integer consumerId, @RequestBody AddressBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addAddress(bean, consumerId, lang); }

    @PutMapping("/{id}")
    public AddressBean update(@PathVariable Integer id, @PathVariable Integer consumerId, @RequestBody AddressBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateAddress(bean, consumerId, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id, @PathVariable Integer consumerId) { gateway.deleteAddress(id, consumerId); }
}
