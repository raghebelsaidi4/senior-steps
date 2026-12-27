package net.senior.spring.bl.manager.adminUser;

import net.senior.spring.bl.exception.BusinessException;
import net.senior.spring.bl.exception.ResourceNotFoundException;
import net.senior.spring.bl.exception.ValidationException;
import net.senior.spring.bl.transformer.AdminUserTransformer;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import net.senior.common.bean.AdminUserBean;
import net.senior.spring.dal.entity.AdminUser;
import net.senior.spring.dal.repository.AdminUserRepository;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdminManagerImpl implements AdminManager {

    private final AdminUserRepository adminUserRepository;
    //private final PasswordEncoder passwordEncoder;

    private final AdminUserTransformer transformer;

    @Autowired
    public AdminManagerImpl(
            AdminUserRepository adminUserRepository,
            AdminUserTransformer transformer
    ) {
        this.adminUserRepository = adminUserRepository;
        this.transformer = transformer;
    }


    // =========================
    // ADD
    // =========================

    @Override
    public AdminUserBean addAdmin(AdminUserBean bean) {

        validateBean(bean, true);

        String username = bean.getUsername().trim();

        validateUniqueUsername(username, null);

        AdminUser admin = transformer
                .transformFromBeanToEntity(bean);

        admin.setUsername(username);

admin.setPassword(net.senior.spring.bl.security.PasswordHasher.hash(bean.getPassword()));

        admin.setActive(
                bean.getActive() == null ? true : bean.getActive()
        );

        AdminUser savedAdmin = adminUserRepository.add(admin);

        return transformer.transformFromEntityToBean(savedAdmin, null);
    }

    // =========================
    // UPDATE
    // =========================

    @Override
    public AdminUserBean updateAdmin(AdminUserBean bean) {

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
if (!isBlank(bean.getPassword())) {
            existingAdmin.setPassword(net.senior.spring.bl.security.PasswordHasher.hash(bean.getPassword()));
        }

        AdminUser updatedAdmin =
                adminUserRepository.update(existingAdmin);

        return transformer.transformFromEntityToBean(
                updatedAdmin,
                null
        );
    }

    // =========================
    // DELETE
    // =========================

    @Override
    public void deleteAdmin(Integer adminId) {

        getAdmin(adminId);

        adminUserRepository.delete(adminId);
    }

    // =========================
    // FIND BY ID
    // =========================

    @Override
    @Transactional(readOnly = true)
    public AdminUserBean findAdminById(Integer adminId) {

        AdminUser admin = getAdmin(adminId);

        return transformer.transformFromEntityToBean(admin, null);
    }

    // =========================
    // FIND ALL
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<AdminUserBean> findAllAdmins() {

        return adminUserRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(
                        AdminUser::getUsername,
                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                ))
                .map(admin -> transformer
                        .transformFromEntityToBean(admin, null))
                .collect(Collectors.toList());
    }

    // =========================
    // FIND BY USERNAME
    // =========================

    @Override
    @Transactional(readOnly = true)
    public AdminUserBean findAdminByUsername(String username) {

        if (isBlank(username)) {
            throw new ValidationException("Username is required");
        }

        AdminUser admin = adminUserRepository
                .findByUsername(username.trim());

        if (admin == null) {
            throw new ResourceNotFoundException("Admin not found");
        }

        return transformer.transformFromEntityToBean(admin, null);
    }

    // =========================
    // SEARCH
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<AdminUserBean> searchAdmins(String keyword) {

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
    }

    // =========================
    // FIND BY STATUS
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<AdminUserBean> findAdminsByStatus(Boolean active) {

        if (active == null) {
            throw new ValidationException("Active status is required");
        }

        return adminUserRepository.findByActive(active)
                .stream()
                .map(admin -> transformer
                        .transformFromEntityToBean(admin, null))
                .collect(Collectors.toList());
    }

    // =========================
    // UPDATE STATUS
    // =========================

    @Override
    public AdminUserBean updateAdminStatus(
            Integer adminId,
            Boolean active) {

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
    }

    // =========================
    // AUTHENTICATE
    // =========================

    @Override
    @Transactional(readOnly = true)
    public AdminUserBean authenticateAdmin(
            String username,
            String password) {

        if (isBlank(username) || isBlank(password)) {
            throw new ValidationException(
                    "Username and password are required"
            );
        }

        AdminUser admin = adminUserRepository
                .findByUsername(username.trim());

        // Use the same message for invalid username and password.
if (admin == null || !net.senior.spring.bl.security.PasswordHasher.verify(password, admin.getPassword())) {
            throw new BusinessException("Invalid username or password");
        }

        if (!Boolean.TRUE.equals(admin.getActive())) {
            throw new BusinessException("Admin account is inactive");
        }

        return transformer.transformFromEntityToBean(admin, null);
    }

    // =========================
    // COUNT
    // =========================

    @Override
    @Transactional(readOnly = true)
    public Long countAdmins() {

        return adminUserRepository.count();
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