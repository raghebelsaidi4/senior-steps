package net.senior.spring.rest.controller;

import net.senior.common.bean.ProductBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/providers/{providerId}/products")
@RequireRoles({"ADMIN", "PROVIDER"})
public class ProductController {
    private final SeniorBLGateway gateway;
    public ProductController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @PublicAccess
    public List<ProductBean> findAll(@PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findAllProducts(providerId, lang); }

    @GetMapping("/{id}") @PublicAccess
    public ProductBean find(@PathVariable Integer id, @PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findProductById(id, providerId, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ProductBean add(@PathVariable Integer providerId, @RequestBody ProductBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addProduct(bean, providerId, lang); }

    @PutMapping("/{id}")
    public ProductBean update(@PathVariable Integer id, @PathVariable Integer providerId, @RequestBody ProductBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateProduct(bean, providerId, lang);
    }

    @PatchMapping("/{id}/activate")
    public ProductBean activate(@PathVariable Integer id, @PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.activateProduct(id, providerId, lang); }

    @PatchMapping("/{id}/deactivate")
    public ProductBean deactivate(@PathVariable Integer id, @PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.deactivateProduct(id, providerId, lang); }
}
