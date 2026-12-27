package net.senior.spring.mvc.config;

import net.senior.spring.bl.SeniorBLGateway;
import net.senior.common.bean.AdminUserBean;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AdminBootstrap {
    private final SeniorBLGateway gateway;

    public AdminBootstrap(SeniorBLGateway gateway) {
        this.gateway = gateway;
    }

    @EventListener(ContextRefreshedEvent.class)
    public void createFirstAdmin() {
        String name = System.getenv("ADMIN_USERNAME");
        String password = System.getenv("ADMIN_PASSWORD");
        if (name == null || password == null || gateway.countAdmins() > 0) return;
        AdminUserBean admin = new AdminUserBean();
        admin.setUsername(name);
        admin.setPassword(password);
        admin.setActive(true);
        gateway.addAdmin(admin);
    }
}
