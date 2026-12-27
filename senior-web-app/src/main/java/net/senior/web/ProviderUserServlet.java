package net.senior.web;

import net.senior.common.bean.ProviderUserBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/providerUsers")
public class ProviderUserServlet extends BaseCrudServlet<ProviderUserBean> {
    public ProviderUserServlet() { super("providerUsers", "providerId"); }

    @Override protected ProviderUserBean newBean() { return new ProviderUserBean(); }

    @Override protected List<ProviderUserBean> list(Integer owner, String lang) { return gateway.findAllProviderUsers(owner, lang); }

    @Override protected ProviderUserBean find(Integer id, Integer owner, String lang) { return gateway.findProviderUserById(id, owner, lang); }

    @Override protected void save(ProviderUserBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addProviderUser(bean, owner, lang);
        else gateway.updateProviderUser(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteProviderUser(id, owner); }
}
