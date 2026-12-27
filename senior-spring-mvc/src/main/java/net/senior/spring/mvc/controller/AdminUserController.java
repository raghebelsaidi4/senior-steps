package net.senior.spring.mvc.controller;

import net.senior.common.bean.AdminUserBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admins")
public class AdminUserController extends CrudController<AdminUserBean> {
    public AdminUserController() { super("admins", null); }

    @Override protected AdminUserBean newBean() { return new AdminUserBean(); }

    @Override protected List<AdminUserBean> list(Integer owner, String lang) { return gateway.findAllAdmins(); }

    @Override protected AdminUserBean find(Integer id, Integer owner, String lang) { return gateway.findAdminById(id); }

    @Override protected void save(AdminUserBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addAdmin(bean);
        else gateway.updateAdmin(bean);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteAdmin(id); }
}
