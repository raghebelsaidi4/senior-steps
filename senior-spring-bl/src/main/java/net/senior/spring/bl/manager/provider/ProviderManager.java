package net.senior.spring.bl.manager.provider;

import net.senior.common.bean.ProviderBean;

import java.util.List;

public interface ProviderManager {

    // Create
    ProviderBean addProvider(ProviderBean providerBean, String lang);

    // Update
    ProviderBean updateProvider(ProviderBean providerBean, String lang);

    // Delete
    void deleteProvider(Integer providerId);

    // Find
    ProviderBean findProviderById(Integer providerId, String lang);

    ProviderBean findProviderByHotline(String hotline, String lang);

    // Retrieve
    List<ProviderBean> findAllProviders(String lang);

    List<ProviderBean> findProvidersWithBranches(String lang);

    List<ProviderBean> findProvidersWithoutBranches(String lang);

    List<ProviderBean> findProvidersWithCategories(String lang);

    List<ProviderBean> findProvidersWithoutCategories(String lang);

    List<ProviderBean> findProvidersWithUsers(String lang);

    List<ProviderBean> findProvidersWithoutUsers(String lang);

    // Search
    List<ProviderBean> searchProviders(String keyword, String lang);

    // Count
    Long countProviders();

    Long countProvidersWithBranches();

    Long countProvidersWithCategories();

    Long countProvidersWithUsers();
}