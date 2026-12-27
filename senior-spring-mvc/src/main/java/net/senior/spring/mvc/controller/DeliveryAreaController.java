package net.senior.spring.mvc.controller;

import net.senior.common.bean.DeliveryAreaBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/deliveryAreas")
public class DeliveryAreaController extends CrudController<DeliveryAreaBean> {
    public DeliveryAreaController() { super("deliveryAreas", "providerId"); }

    @Override protected DeliveryAreaBean newBean() { return new DeliveryAreaBean(); }

    @Override protected List<DeliveryAreaBean> list(Integer owner, String lang) { return gateway.findAllDeliveryAreas(owner, lang); }

    @Override protected DeliveryAreaBean find(Integer id, Integer owner, String lang) { return gateway.findDeliveryAreaById(id, owner, lang); }

    @Override protected void save(DeliveryAreaBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addDeliveryArea(bean, owner, lang);
        else gateway.updateDeliveryArea(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteDeliveryArea(id, owner); }
}
