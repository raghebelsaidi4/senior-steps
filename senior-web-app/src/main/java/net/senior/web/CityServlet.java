package net.senior.web;

import net.senior.common.bean.CityBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/cities")
public class CityServlet extends BaseCrudServlet<CityBean> {
    public CityServlet() { super("cities", null); }

    @Override protected CityBean newBean() { return new CityBean(); }

    @Override protected List<CityBean> list(Integer owner, String lang) { return gateway.findAllCities(lang); }

    @Override protected CityBean find(Integer id, Integer owner, String lang) { return gateway.findCityById(id, lang); }

    @Override protected void save(CityBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addCity(bean, lang);
        else gateway.updateCity(bean, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteCity(id); }
}
