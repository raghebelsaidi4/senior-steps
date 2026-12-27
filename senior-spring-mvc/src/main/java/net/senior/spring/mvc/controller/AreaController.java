package net.senior.spring.mvc.controller;

import net.senior.common.bean.AreaBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/areas")
public class AreaController extends CrudController<AreaBean> {
    public AreaController() { super("areas", null); }

    @Override protected AreaBean newBean() { return new AreaBean(); }

    @Override protected List<AreaBean> list(Integer owner, String lang) { return gateway.findAllAreas(lang); }

    @Override protected AreaBean find(Integer id, Integer owner, String lang) { return gateway.findAreaById(id, lang); }

    @Override protected void save(AreaBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addArea(bean, lang);
        else gateway.updateArea(bean, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteArea(id); }
}
