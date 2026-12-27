package net.senior.web;

import net.senior.common.bean.DeliveryAreaBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/deliveryAreas")
public class DeliveryAreaServlet extends BaseCrudServlet<DeliveryAreaBean> {
    public DeliveryAreaServlet() { super("deliveryAreas", "providerId"); }

    @Override protected DeliveryAreaBean newBean() { return new DeliveryAreaBean(); }

    @Override protected List<DeliveryAreaBean> list(Integer owner, String lang) { return gateway.findAllDeliveryAreas(owner, lang); }

    @Override protected DeliveryAreaBean find(Integer id, Integer owner, String lang) { return gateway.findDeliveryAreaById(id, owner, lang); }

    @Override protected void save(DeliveryAreaBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addDeliveryArea(bean, owner, lang);
        else gateway.updateDeliveryArea(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteDeliveryArea(id, owner); }
}
