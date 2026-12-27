package net.senior.web.security;

import net.senior.bll.SeniorBLGateway;
import net.senior.common.bean.AdminUserBean;
import javax.servlet.*;

public class AdminBootstrap implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent event) {
        String name = System.getenv("ADMIN_USERNAME");
        String password = System.getenv("ADMIN_PASSWORD");
        if (name == null || password == null) return;
        SeniorBLGateway gateway = new SeniorBLGateway();
        if (gateway.countAdmins() > 0) return;
        AdminUserBean admin = new AdminUserBean();
        admin.setUsername(name);
        admin.setPassword(password);
        admin.setActive(true);
        gateway.addAdmin(admin);
    }

    @Override public void contextDestroyed(ServletContextEvent event) { }
}
