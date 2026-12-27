package net.senior.spring.rest.controller;

import net.senior.common.bean.BranchBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/providers/{providerId}/branches")
@RequireRoles({"ADMIN", "PROVIDER"})
public class BranchController {
    private final SeniorBLGateway gateway;
    public BranchController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @PublicAccess
    public List<BranchBean> findAll(@PathVariable Integer providerId, @RequestParam(defaultValue = "en") String lang) { return gateway.findAllBranches(providerId, lang); }

    @GetMapping("/{id}") @PublicAccess
    public BranchBean find(@PathVariable Integer providerId, @PathVariable Integer id, @RequestParam(defaultValue = "en") String lang) { return gateway.findBranchById(id, providerId, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public BranchBean add(@PathVariable Integer providerId, @RequestBody BranchBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addBranch(bean, providerId, lang); }

    @PutMapping("/{id}")
    public BranchBean update(@PathVariable Integer id, @PathVariable Integer providerId, @RequestBody BranchBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateBranch(bean, providerId, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id, @PathVariable Integer providerId) { gateway.deleteBranch(id, providerId); }
}
