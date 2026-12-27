package net.senior.bll.manager.providerUser;

import net.senior.bll.exception.BusinessException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.transformer.ProviderUserTransformer;
import net.senior.common.bean.ProviderUserBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.dal.annotation.Branch;
import net.senior.dal.annotation.Provider;
import net.senior.dal.annotation.ProviderUser;
import net.senior.dal.repository.BranchRepository;
import net.senior.dal.repository.ProviderRepository;
import net.senior.dal.repository.ProviderUserRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class ProviderUserManagerImpl
        implements ProviderUserManager, SeniorConstant {

    private final ProviderUserRepository providerUserRepository;
    private final ProviderRepository providerRepository;
    private final BranchRepository branchRepository;


    private final ProviderUserTransformer transformer =
            new ProviderUserTransformer();

    public ProviderUserManagerImpl(
            ProviderUserRepository providerUserRepository,
            ProviderRepository providerRepository,
            BranchRepository branchRepository) {

        this.providerUserRepository = providerUserRepository;
        this.providerRepository = providerRepository;
        this.branchRepository = branchRepository;
    }

    // =========================
    // ADD
    // =========================

    @Override
    public ProviderUserBean addProviderUser(
            ProviderUserBean bean,
            Integer providerId,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);
            validateBean(bean, true);

            Provider provider = getProvider(providerId);
            Branch branch = getOwnedBranch(bean.getBranchId(), providerId);

            validateUniqueUsername(bean.getUsername(), null);

            ProviderUser user = transformer
                    .transformFromBeanToEntity(bean);

            user.setUsername(bean.getUsername().trim());
            user.setActive(bean.getActive() == null ? true : bean.getActive());
            user.setProvider(provider);
            user.setBranch(branch);
            user.setPassword(net.senior.bll.security.PasswordHasher.hash(bean.getPassword()));

            ProviderUser savedUser = providerUserRepository.add(user);

            return transformer.transformFromEntityToBean(savedUser, lang);
        });
    }

    // =========================
    // UPDATE
    // =========================

    @Override
    public ProviderUserBean updateProviderUser(
            ProviderUserBean bean,
            Integer providerId,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);
            validateBean(bean, false);

            if (bean.getId() == null || bean.getId() <= 0) {
                throw new ValidationException("Provider user ID is required");
            }

            ProviderUser existingUser =
                    getOwnedProviderUser(bean.getId(), providerId);

            String username = bean.getUsername().trim();

            validateUniqueUsername(username, existingUser.getId());

            Branch branch = getOwnedBranch(bean.getBranchId(), providerId);

            existingUser.setUsername(username);
            existingUser.setBranch(branch);

            if (bean.getActive() != null) {
                existingUser.setActive(bean.getActive());
            }

            // use passwordEncoder later
            // An empty password means keep the current password.
if (!isBlank(bean.getPassword())) {
                existingUser.setPassword(net.senior.bll.security.PasswordHasher.hash(bean.getPassword()));
            }

            ProviderUser updatedUser =
                    providerUserRepository.update(existingUser);

            return transformer.transformFromEntityToBean(updatedUser, lang);
        });
    }

    // =========================
    // DELETE
    // =========================

    @Override
    public void deleteProviderUser(Integer userId, Integer providerId) {

        HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);

            getOwnedProviderUser(userId, providerId);

            providerUserRepository.delete(userId);

            return null;
        });
    }

    // =========================
    // FIND BY ID
    // =========================

    @Override
    public ProviderUserBean findProviderUserById(
            Integer userId,
            Integer providerId,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);

            ProviderUser user = getOwnedProviderUser(userId, providerId);

            return transformer.transformFromEntityToBean(user, lang);
        });
    }

    // =========================
    // FIND ALL
    // =========================

    @Override
    public List<ProviderUserBean> findAllProviderUsers(
            Integer providerId,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);

            getProvider(providerId);

            return providerUserRepository.findByProviderId(providerId)
                    .stream()
                    .sorted(Comparator.comparing(
                            ProviderUser::getUsername,
                            Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                    ))
                    .map(user -> transformer
                            .transformFromEntityToBean(user, lang))
                    .collect(Collectors.toList());
        });
    }

    // =========================
    // FIND BY BRANCH
    // =========================

    @Override
    public List<ProviderUserBean> findProviderUsersByBranch(
            Integer branchId,
            Integer providerId,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);

            getOwnedBranch(branchId, providerId);

            return providerUserRepository.findByBranchId(branchId)
                    .stream()
                    .filter(user -> user.getProvider() != null
                            && providerId.equals(user.getProvider().getId()))
                    .map(user -> transformer
                            .transformFromEntityToBean(user, lang))
                    .collect(Collectors.toList());
        });
    }

    // =========================
    // SEARCH
    // =========================

    @Override
    public List<ProviderUserBean> searchProviderUsers(
            String keyword,
            Integer providerId,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);

            getProvider(providerId);

            if (isBlank(keyword)) {
                return providerUserRepository.findByProviderId(providerId)
                        .stream()
                        .map(user -> transformer
                                .transformFromEntityToBean(user, lang))
                        .collect(Collectors.toList());
            }

            String normalizedKeyword =
                    keyword.trim().toLowerCase(Locale.ROOT);

            return providerUserRepository.findByProviderId(providerId)
                    .stream()
                    .filter(user -> user.getUsername() != null
                            && user.getUsername()
                            .toLowerCase(Locale.ROOT)
                            .contains(normalizedKeyword))
                    .map(user -> transformer
                            .transformFromEntityToBean(user, lang))
                    .collect(Collectors.toList());
        });
    }

    // =========================
    // FIND BY STATUS
    // =========================

    @Override
    public List<ProviderUserBean> findProviderUsersByStatus(
            Boolean active,
            Integer providerId,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);

            if (active == null) {
                throw new ValidationException("Active status is required");
            }

            getProvider(providerId);

            return providerUserRepository
                    .findByProviderIdAndActive(providerId, active)
                    .stream()
                    .map(user -> transformer
                            .transformFromEntityToBean(user, lang))
                    .collect(Collectors.toList());
        });
    }

    // =========================
    // UPDATE STATUS
    // =========================

    @Override
    public ProviderUserBean updateProviderUserStatus(
            Integer userId,
            Integer providerId,
            Boolean active,
            String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);
            validateProviderId(providerId);

            if (active == null) {
                throw new ValidationException("Active status is required");
            }

            ProviderUser user = getOwnedProviderUser(userId, providerId);

            user.setActive(active);

            ProviderUser updatedUser =
                    providerUserRepository.update(user);

            return transformer.transformFromEntityToBean(updatedUser, lang);
        });
    }

    // =========================
    // COUNT
    // =========================

    @Override
    public Long countProviderUsers(Integer providerId) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            getProvider(providerId);

            return providerUserRepository.countByProviderId(providerId);
        });
    }

    // =========================
    // PRIVATE HELPERS
    // =========================

    private Provider getProvider(Integer providerId) {

        Provider provider = providerRepository.findById(providerId);

        if (provider == null) {
            throw new ResourceNotFoundException("Provider not found");
        }

        return provider;
    }

    private Branch getOwnedBranch(Integer branchId, Integer providerId) {

        if (branchId == null || branchId <= 0) {
            throw new ValidationException("Branch ID is required");
        }

        Branch branch = branchRepository.findById(branchId);

        if (branch == null
                || branch.getProvider() == null
                || !providerId.equals(branch.getProvider().getId())) {

            throw new ResourceNotFoundException(
                    "Branch not found for this provider"
            );
        }

        return branch;
    }

    private ProviderUser getOwnedProviderUser(
            Integer userId,
            Integer providerId) {

        if (userId == null || userId <= 0) {
            throw new ValidationException("Provider user ID is required");
        }

        ProviderUser user = providerUserRepository.findById(userId);

        if (user == null
                || user.getProvider() == null
                || !providerId.equals(user.getProvider().getId())) {

            throw new ResourceNotFoundException("Provider user not found");
        }

        return user;
    }

    private void validateUniqueUsername(
            String username,
            Integer excludedUserId) {

        ProviderUser existingUser =
                providerUserRepository.findByUsername(username);

        if (existingUser != null
                && !existingUser.getId().equals(excludedUserId)) {

            throw new BusinessException("Username already exists");
        }
    }

    private void validateBean(ProviderUserBean bean, boolean passwordRequired) {

        if (bean == null) {
            throw new ValidationException("Provider user data is required");
        }

        if (isBlank(bean.getUsername())) {
            throw new ValidationException("Username is required");
        }

        if (passwordRequired && isBlank(bean.getPassword())) {
            throw new ValidationException("Password is required");
        }

        if (!isBlank(bean.getPassword()) && bean.getPassword().length() < 8) {
            throw new ValidationException(
                    "Password must contain at least 8 characters"
            );
        }

        if (bean.getBranchId() == null || bean.getBranchId() <= 0) {
            throw new ValidationException("Branch ID is required");
        }
    }

    private void validateProviderId(Integer providerId) {

        if (providerId == null || providerId <= 0) {
            throw new ValidationException("Provider ID is required");
        }
    }

    private void validateLanguage(String lang) {

        if (!LANG_AR.equals(lang) && !LANG_EN.equals(lang)) {
            throw new ValidationException("Unsupported language");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    @Override
    public net.senior.common.bean.ProviderUserBean authenticateProviderUser(String login, String password) {
        return net.senior.dal.util.HibernateConnectionManager.executeInTransaction(session -> {
            if (login == null || password == null) return null;
            var user = providerUserRepository.findByUsername(login.trim());
            if (user == null || !Boolean.TRUE.equals(user.getActive()) || !net.senior.bll.security.PasswordHasher.verify(password, user.getPassword())) return null;
            return transformer.transformFromEntityToBean(user, "ar");
        });
    }
}
