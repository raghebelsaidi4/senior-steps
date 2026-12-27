package net.senior.bll.manager.provider;

import net.senior.bll.exception.DuplicateResourceException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.manager.provider.ProviderManager;
import net.senior.common.bean.ProviderBean;
import net.senior.dal.annotation.Provider;
import net.senior.dal.repository.ProviderRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static net.senior.common.constant.SeniorConstant.LANG_AR;
import static net.senior.common.constant.SeniorConstant.LANG_EN;

public class ProviderManagerImpl implements ProviderManager {

    private final ProviderRepository providerRepository;

    public ProviderManagerImpl(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    // =========================
    // Create
    // =========================

    @Override
    public ProviderBean addProvider(ProviderBean providerBean, String lang) {

        validateLanguage(lang);
        validateProviderBean(providerBean);

        return HibernateConnectionManager.executeInTransaction(session -> {

            String nameAr = normalize(providerBean.getNameAr());
            String nameEn = normalize(providerBean.getNameEn());
            String hotline = normalize(providerBean.getHotline());

            validateUniqueNames(nameAr, nameEn, null);
            validateUniqueHotline(hotline, null);

            Provider provider = transformBeanToEntity(providerBean);

            provider.setNameAr(nameAr);
            provider.setNameEn(nameEn);
            provider.setHotline(hotline);

            providerRepository.add(provider);

            return transformEntityToBean(provider, lang);
        });
    }

    // =========================
    // Update
    // =========================

    @Override
    public ProviderBean updateProvider(ProviderBean providerBean, String lang) {

        validateLanguage(lang);
        validateProviderBean(providerBean);

        if (providerBean.getId() == null) {
            throw new ValidationException("Provider ID is required.");
        }

        return HibernateConnectionManager.executeInTransaction(session -> {

            Provider existingProvider = getProviderOrThrow(providerBean.getId());

            String nameAr = normalize(providerBean.getNameAr());
            String nameEn = normalize(providerBean.getNameEn());
            String hotline = normalize(providerBean.getHotline());

            validateUniqueNames(nameAr, nameEn, existingProvider.getId());
            validateUniqueHotline(hotline, existingProvider.getId());

            existingProvider.setNameAr(nameAr);
            existingProvider.setNameEn(nameEn);
            existingProvider.setHotline(hotline);
            existingProvider.setLogoPathAr(normalize(providerBean.getLogoPathAr()));
            existingProvider.setLogoPathEn(normalize(providerBean.getLogoPathEn()));

            Provider updatedProvider = providerRepository.update(existingProvider);

            return transformEntityToBean(updatedProvider, lang);
        });
    }

    // =========================
    // Delete
    // =========================

    @Override
    public void deleteProvider(Integer providerId) {

        validateId(providerId);

        HibernateConnectionManager.executeInTransaction(session -> {

            Provider provider = getProviderOrThrow(providerId);

            if (!provider.getBranches().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete provider because it has branches."
                );
            }

            if (!provider.getCategories().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete provider because it has categories."
                );
            }

            if (!provider.getProviderUsers().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete provider because it has users."
                );
            }

            providerRepository.delete(providerId);

            return null;
        });
    }

    // =========================
    // Find
    // =========================

    @Override
    public ProviderBean findProviderById(Integer providerId, String lang) {

        validateLanguage(lang);
        validateId(providerId);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Provider provider = getProviderOrThrow(providerId);

            return transformEntityToBean(provider, lang);
        });
    }

    @Override
    public ProviderBean findProviderByHotline(String hotline, String lang) {

        validateLanguage(lang);
        hotline = normalize(hotline);

        if (hotline == null) {
            throw new ValidationException("Hotline is required.");
        }

        final String searchHotline = hotline;

        return HibernateConnectionManager.executeInTransaction(session -> {

            Provider provider =
                    providerRepository.findByHotline(searchHotline);

            if (provider == null) {
                throw new ResourceNotFoundException(
                        "Provider not found with hotline: " + searchHotline
                );
            }

            return transformEntityToBean(provider, lang);
        });
    }

    // =========================
    // Retrieve
    // =========================

    @Override
    public List<ProviderBean> findAllProviders(String lang) {

        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<Provider> providers =
                    LANG_AR.equals(lang)
                            ? providerRepository.findAllOrderByNameAr()
                            : providerRepository.findAllOrderByNameEn();

            return transformList(providers, lang);
        });
    }

    @Override
    public List<ProviderBean> findProvidersWithBranches(String lang) {

        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session ->
                transformList(
                        providerRepository.findProvidersWithBranches(),
                        lang
                )
        );
    }

    @Override
    public List<ProviderBean> findProvidersWithoutBranches(String lang) {

        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session ->
                transformList(
                        providerRepository.findProvidersWithoutBranches(),
                        lang
                )
        );
    }

    @Override
    public List<ProviderBean> findProvidersWithCategories(String lang) {

        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session ->
                transformList(
                        providerRepository.findProvidersWithCategories(),
                        lang
                )
        );
    }

    @Override
    public List<ProviderBean> findProvidersWithoutCategories(String lang) {

        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session ->
                transformList(
                        providerRepository.findProvidersWithoutCategories(),
                        lang
                )
        );
    }

    @Override
    public List<ProviderBean> findProvidersWithUsers(String lang) {

        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session ->
                transformList(
                        providerRepository.findProvidersWithUsers(),
                        lang
                )
        );
    }

    @Override
    public List<ProviderBean> findProvidersWithoutUsers(String lang) {

        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session ->
                transformList(
                        providerRepository.findProvidersWithoutUsers(),
                        lang
                )
        );
    }

    // =========================
    // Search
    // =========================

    @Override
    public List<ProviderBean> searchProviders(String keyword, String lang) {

        validateLanguage(lang);

        keyword = normalize(keyword);

        if (keyword == null) {
            throw new ValidationException("Search keyword is required.");
        }

        final String searchKeyword = keyword;

        return HibernateConnectionManager.executeInTransaction(session -> {

            Map<Integer, Provider> results = new LinkedHashMap<>();

            for (Provider provider :
                    providerRepository.searchByNameAr(searchKeyword)) {
                results.put(provider.getId(), provider);
            }

            for (Provider provider :
                    providerRepository.searchByNameEn(searchKeyword)) {
                results.put(provider.getId(), provider);
            }

            return transformList(
                    new ArrayList<>(results.values()),
                    lang
            );
        });
    }

    // =========================
    // Count
    // =========================

    @Override
    public Long countProviders() {

        return HibernateConnectionManager.executeInTransaction(session ->
                providerRepository.count()
        );
    }

    @Override
    public Long countProvidersWithBranches() {

        return HibernateConnectionManager.executeInTransaction(session ->
                providerRepository.countProvidersWithBranches()
        );
    }

    @Override
    public Long countProvidersWithCategories() {

        return HibernateConnectionManager.executeInTransaction(session ->
                providerRepository.countProvidersWithCategories()
        );
    }

    @Override
    public Long countProvidersWithUsers() {

        return HibernateConnectionManager.executeInTransaction(session ->
                providerRepository.countProvidersWithUsers()
        );
    }

    // =========================
    // Helper Methods
    // =========================

    private Provider getProviderOrThrow(Integer providerId) {

        Provider provider = providerRepository.findById(providerId);

        if (provider == null) {
            throw new ResourceNotFoundException(
                    "Provider not found with ID: " + providerId
            );
        }

        return provider;
    }

    private void validateProviderBean(ProviderBean bean) {

        if (bean == null) {
            throw new ValidationException("Provider data is required.");
        }

        if (normalize(bean.getHotline()) == null) {
            throw new ValidationException("Hotline is required.");
        }

        if (normalize(bean.getLogoPathAr()) == null) {
            throw new ValidationException("Arabic logo path is required.");
        }

        if (normalize(bean.getLogoPathEn()) == null) {
            throw new ValidationException("English logo path is required.");
        }
    }

    private void validateUniqueNames(
            String nameAr,
            String nameEn,
            Integer excludedProviderId
    ) {

        if (nameAr != null) {
            Provider existing = providerRepository.findByNameAr(nameAr);

            if (existing != null &&
                    !existing.getId().equals(excludedProviderId)) {
                throw new DuplicateResourceException(
                        "Arabic provider name already exists."
                );
            }
        }

        if (nameEn != null) {
            Provider existing = providerRepository.findByNameEn(nameEn);

            if (existing != null &&
                    !existing.getId().equals(excludedProviderId)) {
                throw new DuplicateResourceException(
                        "English provider name already exists."
                );
            }
        }
    }

    private void validateUniqueHotline(
            String hotline,
            Integer excludedProviderId
    ) {

        Provider existing = providerRepository.findByHotline(hotline);

        if (existing != null &&
                !existing.getId().equals(excludedProviderId)) {
            throw new DuplicateResourceException(
                    "Provider hotline already exists."
            );
        }
    }

    private void validateLanguage(String lang) {

        if (!LANG_AR.equals(lang) && !LANG_EN.equals(lang)) {
            throw new ValidationException(
                    "Language must be either 'ar' or 'en'."
            );
        }
    }

    private void validateId(Integer id) {

        if (id == null || id <= 0) {
            throw new ValidationException("Invalid provider ID.");
        }
    }

    private String normalize(String value) {

        if (value == null) {
            return null;
        }

        String normalized = value.trim();

        return normalized.isEmpty() ? null : normalized;
    }

    // =========================
    // Transformation
    // =========================

    private Provider transformBeanToEntity(ProviderBean bean) {

        Provider provider = new Provider();

        provider.setNameAr(normalize(bean.getNameAr()));
        provider.setNameEn(normalize(bean.getNameEn()));
        provider.setHotline(normalize(bean.getHotline()));
        provider.setLogoPathAr(normalize(bean.getLogoPathAr()));
        provider.setLogoPathEn(normalize(bean.getLogoPathEn()));

        return provider;
    }

    private ProviderBean transformEntityToBean(
            Provider provider,
            String lang
    ) {

        if (provider == null) {
            return null;
        }

        ProviderBean bean = new ProviderBean();

        bean.setId(provider.getId());
        bean.setNameAr(provider.getNameAr());
        bean.setNameEn(provider.getNameEn());
        bean.setHotline(provider.getHotline());
        bean.setLogoPathAr(provider.getLogoPathAr());
        bean.setLogoPathEn(provider.getLogoPathEn());

        bean.setName(
                LANG_AR.equals(lang)
                        ? provider.getNameAr()
                        : provider.getNameEn()
        );

        return bean;
    }

    private List<ProviderBean> transformList(
            List<Provider> providers,
            String lang
    ) {

        List<ProviderBean> result = new ArrayList<>();

        for (Provider provider : providers) {
            result.add(transformEntityToBean(provider, lang));
        }

        return result;
    }
}