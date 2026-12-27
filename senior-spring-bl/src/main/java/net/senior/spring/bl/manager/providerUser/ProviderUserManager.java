package net.senior.spring.bl.manager.providerUser;

import net.senior.common.bean.ProviderUserBean;

import java.util.List;

public interface ProviderUserManager {

    ProviderUserBean addProviderUser(
            ProviderUserBean bean,
            Integer providerId,
            String lang
    );

    ProviderUserBean updateProviderUser(
            ProviderUserBean bean,
            Integer providerId,
            String lang
    );

    void deleteProviderUser(Integer userId, Integer providerId);

    ProviderUserBean findProviderUserById(
            Integer userId,
            Integer providerId,
            String lang
    );

    List<ProviderUserBean> findAllProviderUsers(
            Integer providerId,
            String lang
    );

    List<ProviderUserBean> findProviderUsersByBranch(
            Integer branchId,
            Integer providerId,
            String lang
    );

    List<ProviderUserBean> searchProviderUsers(
            String keyword,
            Integer providerId,
            String lang
    );

    List<ProviderUserBean> findProviderUsersByStatus(
            Boolean active,
            Integer providerId,
            String lang
    );

    ProviderUserBean updateProviderUserStatus(
            Integer userId,
            Integer providerId,
            Boolean active,
            String lang
    );

    Long countProviderUsers(Integer providerId);

    net.senior.common.bean.ProviderUserBean authenticateProviderUser(String login, String password);
}
