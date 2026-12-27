package net.senior.web;

import net.senior.common.bean.AdminUserBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/admins")
public class AdminUserServlet extends BaseCrudServlet<AdminUserBean> {
    public AdminUserServlet() { super("admins", null); }

    @Override protected AdminUserBean newBean() { return new AdminUserBean(); }

    @Override protected List<AdminUserBean> list(Integer owner, String lang) { return gateway.findAllAdmins(); }

    @Override protected AdminUserBean find(Integer id, Integer owner, String lang) { return gateway.findAdminById(id); }

    @Override protected void save(AdminUserBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addAdmin(bean);
        else gateway.updateAdmin(bean);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteAdmin(id); }
}
