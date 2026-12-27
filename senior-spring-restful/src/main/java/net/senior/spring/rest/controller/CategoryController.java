package net.senior.spring.rest.controller;

import net.senior.common.bean.CategoryBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/providers/{providerId}/categories")
@RequireRoles({"ADMIN", "PROVIDER"})
public class CategoryController {
    private final SeniorBLGateway gateway;
    public CategoryController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @PublicAccess
    public List<CategoryBean> findAll(@PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findAllCategories(providerId, lang); }

    @GetMapping("/{id}") @PublicAccess
    public CategoryBean find(@PathVariable Integer id, @PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findCategoryById(id, providerId, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public CategoryBean add(@PathVariable Integer providerId, @RequestBody CategoryBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addCategory(bean, providerId, lang); }

    @PutMapping("/{id}")
    public CategoryBean update(@PathVariable Integer id, @PathVariable Integer providerId, @RequestBody CategoryBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateCategory(bean, providerId, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id, @PathVariable Integer providerId) { gateway.deleteCategory(id, providerId); }
}
