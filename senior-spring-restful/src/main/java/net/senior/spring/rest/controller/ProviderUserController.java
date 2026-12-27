package net.senior.spring.rest.controller;

import net.senior.common.bean.ProviderUserBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/providers/{providerId}/providerUsers")
@RequireRoles({"ADMIN", "PROVIDER"})
public class ProviderUserController {
    private final SeniorBLGateway gateway;
    public ProviderUserController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping
    public List<ProviderUserBean> findAll(@PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findAllProviderUsers(providerId, lang); }

    @GetMapping("/{id}")
    public ProviderUserBean find(@PathVariable Integer id, @PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findProviderUserById(id, providerId, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ProviderUserBean add(@PathVariable Integer providerId, @RequestBody ProviderUserBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addProviderUser(bean, providerId, lang); }

    @PutMapping("/{id}")
    public ProviderUserBean update(@PathVariable Integer id, @PathVariable Integer providerId, @RequestBody ProviderUserBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateProviderUser(bean, providerId, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id, @PathVariable Integer providerId) { gateway.deleteProviderUser(id, providerId); }
}
