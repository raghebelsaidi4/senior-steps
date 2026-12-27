package net.senior.spring.mvc.controller;

import net.senior.common.bean.AddressBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/addresses")
public class AddressController extends CrudController<AddressBean> {
    public AddressController() { super("addresses", "consumerId"); }

    @Override protected AddressBean newBean() { return new AddressBean(); }

    @Override protected List<AddressBean> list(Integer owner, String lang) { return gateway.findAllAddresses(owner, lang); }

    @Override protected AddressBean find(Integer id, Integer owner, String lang) { return gateway.findAddressById(id, owner, lang); }

    @Override protected void save(AddressBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addAddress(bean, owner, lang);
        else gateway.updateAddress(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteAddress(id, owner); }
}
