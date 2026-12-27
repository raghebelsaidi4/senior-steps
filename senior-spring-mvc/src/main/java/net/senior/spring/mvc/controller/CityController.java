package net.senior.spring.mvc.controller;

import net.senior.common.bean.CityBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cities")
public class CityController extends CrudController<CityBean> {
    public CityController() { super("cities", null); }

    @Override protected CityBean newBean() { return new CityBean(); }

    @Override protected List<CityBean> list(Integer owner, String lang) { return gateway.findAllCities(lang); }

    @Override protected CityBean find(Integer id, Integer owner, String lang) { return gateway.findCityById(id, lang); }

    @Override protected void save(CityBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addCity(bean, lang);
        else gateway.updateCity(bean, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteCity(id); }
}
