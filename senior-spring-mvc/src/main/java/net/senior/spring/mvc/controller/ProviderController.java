package net.senior.spring.mvc.controller;

import net.senior.common.bean.ProviderBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/providers")
public class ProviderController extends CrudController<ProviderBean> {
    public ProviderController() { super("providers", null); }

    @Override protected ProviderBean newBean() { return new ProviderBean(); }

    @Override protected List<ProviderBean> list(Integer owner, String lang) { return gateway.findAllProviders(lang); }

    @Override protected ProviderBean find(Integer id, Integer owner, String lang) { return gateway.findProviderById(id, lang); }

    @Override protected void save(ProviderBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addProvider(bean, lang);
        else gateway.updateProvider(bean, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteProvider(id); }
}
