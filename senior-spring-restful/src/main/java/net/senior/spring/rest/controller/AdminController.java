package net.senior.spring.rest.controller;

import net.senior.common.bean.AdminUserBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admins")
@RequireRoles("ADMIN")
public class AdminController {
    private final SeniorBLGateway gateway;
    public AdminController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping public List<AdminUserBean> findAll() { return gateway.findAllAdmins(); }
    @GetMapping("/{id}") public AdminUserBean find(@PathVariable Integer id) { return gateway.findAdminById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AdminUserBean add(@RequestBody AdminUserBean bean) { return gateway.addAdmin(bean); }
    @PutMapping("/{id}")
    public AdminUserBean update(@PathVariable Integer id, @RequestBody AdminUserBean bean) { bean.setId(id); return gateway.updateAdmin(bean); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { gateway.deleteAdmin(id); }
}
