package net.senior.spring.mvc.controller;

import net.senior.common.bean.ProviderUserBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/providerUsers")
public class ProviderUserController extends CrudController<ProviderUserBean> {
    public ProviderUserController() { super("providerUsers", "providerId"); }

    @Override protected ProviderUserBean newBean() { return new ProviderUserBean(); }

    @Override protected List<ProviderUserBean> list(Integer owner, String lang) { return gateway.findAllProviderUsers(owner, lang); }

    @Override protected ProviderUserBean find(Integer id, Integer owner, String lang) { return gateway.findProviderUserById(id, owner, lang); }

    @Override protected void save(ProviderUserBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addProviderUser(bean, owner, lang);
        else gateway.updateProviderUser(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteProviderUser(id, owner); }
}
