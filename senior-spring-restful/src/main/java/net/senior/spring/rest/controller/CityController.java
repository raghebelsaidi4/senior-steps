package net.senior.spring.rest.controller;

import net.senior.common.bean.CityBean;
import net.senior.spring.bl.SeniorBLGateway;
import net.senior.rest.api.security.PublicAccess;
import net.senior.rest.api.security.RequireRoles;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cities")
@RequireRoles("ADMIN")
public class CityController {
    private final SeniorBLGateway gateway;
    public CityController(SeniorBLGateway gateway) { this.gateway = gateway; }

    @GetMapping @PublicAccess
    public List<CityBean> findAll(@RequestParam(defaultValue = "en") String lang) { return gateway.findAllCities(lang); }

    @GetMapping("/{id}") @PublicAccess
    public CityBean find(@PathVariable Integer id, @RequestParam(defaultValue = "en") String lang) { return gateway.findCityById(id, lang); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public CityBean add(@RequestBody CityBean bean, @RequestParam(defaultValue = "en") String lang) { return gateway.addCity(bean, lang); }

    @PutMapping("/{id}")
    public CityBean update(@PathVariable Integer id, @RequestBody CityBean bean, @RequestParam(defaultValue = "en") String lang) {
        bean.setId(id); return gateway.updateCity(bean, lang);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { gateway.deleteCity(id); }
}
