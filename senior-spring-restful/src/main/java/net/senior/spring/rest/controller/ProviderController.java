package net.senior.spring.rest.controller;

import net.senior.common.bean.ProviderBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/providers")
@RequireRoles("ADMIN")
public class ProviderController {
    private final SeniorBLGateway gateway;
    public ProviderController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @PublicAccess
    public List<ProviderBean> findAll(@RequestParam(defaultValue = "en") String lang) { return gateway.findAllProviders(lang); }

    @GetMapping("/{id}") @PublicAccess
    public ProviderBean find(@PathVariable Integer id, @RequestParam(defaultValue = "en") String lang) { return gateway.findProviderById(id, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ProviderBean add(@RequestBody ProviderBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addProvider(bean, lang); }

    @PutMapping("/{id}")
    public ProviderBean update(@PathVariable Integer id, @RequestBody ProviderBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateProvider(bean, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { gateway.deleteProvider(id); }
}
