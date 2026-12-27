package net.senior.spring.rest.controller;

import net.senior.common.bean.AreaBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/areas")
@RequireRoles("ADMIN")
public class AreaController {
    private final SeniorBLGateway gateway;
    public AreaController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @PublicAccess
    public List<AreaBean> findAll(@RequestParam(defaultValue = "en") String lang) { return gateway.findAllAreas(lang); }

    @GetMapping("/{id}") @PublicAccess
    public AreaBean find(@PathVariable Integer id, @RequestParam(defaultValue = "en") String lang) { return gateway.findAreaById(id, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AreaBean add(@RequestBody AreaBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addArea(bean, lang); }

    @PutMapping("/{id}")
    public AreaBean update(@PathVariable Integer id, @RequestBody AreaBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateArea(bean, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { gateway.deleteArea(id); }
}
