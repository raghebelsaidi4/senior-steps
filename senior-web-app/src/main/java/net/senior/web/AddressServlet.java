package net.senior.web;

import net.senior.common.bean.AddressBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/addresses")
public class AddressServlet extends BaseCrudServlet<AddressBean> {
    public AddressServlet() { super("addresses", "consumerId"); }

    @Override protected AddressBean newBean() { return new AddressBean(); }

    @Override protected List<AddressBean> list(Integer owner, String lang) { return gateway.findAllAddresses(owner, lang); }

    @Override protected AddressBean find(Integer id, Integer owner, String lang) { return gateway.findAddressById(id, owner, lang); }

    @Override protected void save(AddressBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addAddress(bean, owner, lang);
        else gateway.updateAddress(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteAddress(id, owner); }
}
