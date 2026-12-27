package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;

import net.senior.common.bean.ProviderUserBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.spring.dal.entity.ProviderUser;

@Component
public class ProviderUserTransformer
        implements CommonTransformer<ProviderUser, ProviderUserBean>, SeniorConstant {

    @Override
    public ProviderUserBean transformFromEntityToBean(
            ProviderUser entity,
            String lang) {

        if (entity == null) {
            return null;
        }

        ProviderUserBean bean = new ProviderUserBean();

        bean.setId(entity.getId());
        bean.setUsername(entity.getUsername());
        bean.setActive(entity.getActive());

        if (entity.getProvider() != null) {
            bean.setProviderId(entity.getProvider().getId());
        }

        if (entity.getBranch() != null) {
            bean.setBranchId(entity.getBranch().getId());

            bean.setBranchName(
                    LANG_AR.equals(lang)
                            ? entity.getBranch().getNameAr()
                            : entity.getBranch().getNameEn()
            );
        }

        // Never expose the stored password.
        bean.setPassword(null);

        return bean;
    }

    @Override
    public ProviderUser transformFromBeanToEntity(ProviderUserBean bean) {

        if (bean == null) {
            return null;
        }

        ProviderUser entity = new ProviderUser();

        // ID and relationships are resolved by ProviderUserManager.
        entity.setUsername(bean.getUsername());
        entity.setActive(bean.getActive());

        // Password must be encoded by the manager before persistence.

        return entity;
    }
}