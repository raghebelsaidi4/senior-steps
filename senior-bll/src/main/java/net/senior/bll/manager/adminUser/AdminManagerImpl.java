package net.senior.bll.manager.adminUser;

import net.senior.bll.exception.BusinessException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.manager.adminUser.AdminManager;
import net.senior.bll.transformer.AdminUserTransformer;
import net.senior.common.bean.AdminUserBean;
import net.senior.dal.annotation.AdminUser;
import net.senior.dal.repository.AdminUserRepository;
import net.senior.dal.util.HibernateConnectionManager;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class AdminManagerImpl implements AdminManager {

    private final AdminUserRepository adminUserRepository;
    //private final PasswordEncoder passwordEncoder;

    private final AdminUserTransformer transformer =
            new AdminUserTransformer();

    public AdminManagerImpl(
            AdminUserRepository adminUserRepository) {

        this.adminUserRepository = adminUserRepository;
    }

    // =========================
    // ADD
    // =========================

    @Override
    public AdminUserBean addAdmin(AdminUserBean bean) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateBean(bean, true);

            String username = bean.getUsername().trim();

            validateUniqueUsername(username, null);

            AdminUser admin = transformer
                    .transformFromBeanToEntity(bean);

            admin.setUsername(username);

//            admin.setPassword(
//                    passwordEncoder.encode(bean.getPassword())
//            );

            admin.setActive(
                    bean.getActive() == null ? true : bean.getActive()
            );

            AdminUser savedAdmin = adminUserRepository.add(admin);

            return transformer.transformFromEntityToBean(savedAdmin, null);
        });
    }

    // =========================
    // UPDATE
    // =========================

    @Override
    public AdminUserBean updateAdmin(AdminUserBean bean) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateBean(bean, false);

            if (bean.getId() == null || bean.getId() <= 0) {
                throw new ValidationException("Admin ID is required");
            }

            AdminUser existingAdmin = getAdmin(bean.getId());

            String username = bean.getUsername().trim();

            validateUniqueUsername(username, existingAdmin.getId());

            existingAdmin.setUsername(username);

            if (bean.getActive() != null) {
                existingAdmin.setActive(bean.getActive());
            }

            // Change password only when a new password is provided.
//            if (!isBlank(bean.getPassword())) {
//                existingAdmin.setPassword(
//                        passwordEncoder.encode(bean.getPassword())
//                );
//            }

            AdminUser updatedAdmin =
                    adminUserRepository.update(existingAdmin);

            return transformer.transformFromEntityToBean(
                    updatedAdmin,
                    null
            );
        });
    }

    // =========================
    // DELETE
    // =========================

    @Override
    public void deleteAdmin(Integer adminId) {

        HibernateConnectionManager.executeInTransaction(session -> {

            getAdmin(adminId);

            adminUserRepository.delete(adminId);

            return null;
        });
    }

    // =========================
    // FIND BY ID
    // =========================

    @Override
    public AdminUserBean findAdminById(Integer adminId) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            AdminUser admin = getAdmin(adminId);

            return transformer.transformFromEntityToBean(admin, null);
        });
    }

    // =========================
    // FIND ALL
    // =========================

    @Override
    public List<AdminUserBean> findAllAdmins() {

        return HibernateConnectionManager.executeInTransaction(session -> {

            return adminUserRepository.findAll()
                    .stream()
                    .sorted(Comparator.comparing(
                            AdminUser::getUsername,
                            Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                    ))
                    .map(admin -> transformer
                            .transformFromEntityToBean(admin, null))
                    .collect(Collectors.toList());
        });
    }

    // =========================
    // FIND BY USERNAME
    // =========================

    @Override
    public AdminUserBean findAdminByUsername(String username) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            if (isBlank(username)) {
                throw new ValidationException("Username is required");
            }

            AdminUser admin = adminUserRepository
                    .findByUsername(username.trim());

            if (admin == null) {
                throw new ResourceNotFoundException("Admin not found");
            }

            return transformer.transformFromEntityToBean(admin, null);
        });
    }

    // =========================
    // SEARCH
    // =========================

    @Override
    public List<AdminUserBean> searchAdmins(String keyword) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            if (isBlank(keyword)) {
                return adminUserRepository.findAll()
                        .stream()
                        .map(admin -> transformer
                                .transformFromEntityToBean(admin, null))
                        .collect(Collectors.toList());
            }

            return adminUserRepository.searchByUsername(keyword.trim())
                    .stream()
                    .map(admin -> transformer
                            .transformFromEntityToBean(admin, null))
                    .collect(Collectors.toList());
        });
    }

    // =========================
    // FIND BY STATUS
    // =========================

    @Override
    public List<AdminUserBean> findAdminsByStatus(Boolean active) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            if (active == null) {
                throw new ValidationException("Active status is required");
            }

            return adminUserRepository.findByActive(active)
                    .stream()
                    .map(admin -> transformer
                            .transformFromEntityToBean(admin, null))
                    .collect(Collectors.toList());
        });
    }

    // =========================
    // UPDATE STATUS
    // =========================

    @Override
    public AdminUserBean updateAdminStatus(
            Integer adminId,
            Boolean active) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            if (active == null) {
                throw new ValidationException("Active status is required");
            }

            AdminUser admin = getAdmin(adminId);

            admin.setActive(active);

            AdminUser updatedAdmin =
                    adminUserRepository.update(admin);

            return transformer.transformFromEntityToBean(
                    updatedAdmin,
                    null
            );
        });
    }

    // =========================
    // AUTHENTICATE
    // =========================

    @Override
    public AdminUserBean authenticateAdmin(
            String username,
            String password) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            if (isBlank(username) || isBlank(password)) {
                throw new ValidationException(
                        "Username and password are required"
                );
            }

            AdminUser admin = adminUserRepository
                    .findByUsername(username.trim());

            // Use the same message for invalid username and password.
//            if (admin == null
//                    || admin.getPassword() == null
//                    || !passwordEncoder.matches(
//                    password,
//                    admin.getPassword())) {
//
//                throw new BusinessException(
//                        "Invalid username or password"
//                );
//            }

            if (!Boolean.TRUE.equals(admin.getActive())) {
                throw new BusinessException("Admin account is inactive");
            }

            return transformer.transformFromEntityToBean(admin, null);
        });
    }

    // =========================
    // COUNT
    // =========================

    @Override
    public Long countAdmins() {

        return HibernateConnectionManager.executeInTransaction(session ->
                adminUserRepository.count()
        );
    }

    // =========================
    // PRIVATE HELPERS
    // =========================

    private AdminUser getAdmin(Integer adminId) {

        if (adminId == null || adminId <= 0) {
            throw new ValidationException("Admin ID is required");
        }

        AdminUser admin = adminUserRepository.findById(adminId);

        if (admin == null) {
            throw new ResourceNotFoundException("Admin not found");
        }

        return admin;
    }

    private void validateUniqueUsername(
            String username,
            Integer excludedAdminId) {

        AdminUser existingAdmin =
                adminUserRepository.findByUsername(username);

        if (existingAdmin != null
                && !existingAdmin.getId().equals(excludedAdminId)) {

            throw new BusinessException("Username already exists");
        }
    }

    private void validateBean(
            AdminUserBean bean,
            boolean passwordRequired) {

        if (bean == null) {
            throw new ValidationException("Admin data is required");
        }

        if (isBlank(bean.getUsername())) {
            throw new ValidationException("Username is required");
        }

        if (bean.getUsername().trim().length() > 45) {
            throw new ValidationException(
                    "Username must not exceed 45 characters"
            );
        }

        if (passwordRequired && isBlank(bean.getPassword())) {
            throw new ValidationException("Password is required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}