package net.senior.spring.bl.manager.adminUser;

import net.senior.common.bean.AdminUserBean;

import java.util.List;

public interface AdminManager {

    AdminUserBean addAdmin(AdminUserBean bean);

    AdminUserBean updateAdmin(AdminUserBean bean);

    void deleteAdmin(Integer adminId);

    AdminUserBean findAdminById(Integer adminId);

    List<AdminUserBean> findAllAdmins();

    AdminUserBean findAdminByUsername(String username);

    List<AdminUserBean> searchAdmins(String keyword);

    List<AdminUserBean> findAdminsByStatus(Boolean active);

    AdminUserBean updateAdminStatus(Integer adminId, Boolean active);

    AdminUserBean authenticateAdmin(String username, String password);

    Long countAdmins();
}