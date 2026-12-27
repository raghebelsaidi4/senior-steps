
package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;

import net.senior.common.bean.DeliveryAreaBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.spring.dal.entity.DeliveryArea;

@Component
public class DeliveryAreaTransformer
        implements CommonTransformer<DeliveryArea, DeliveryAreaBean>,
        SeniorConstant {

    @Override
    public DeliveryAreaBean transformFromEntityToBean(
            DeliveryArea entity,
            String lang
    ) {

        if (entity == null) {
            return null;
        }

        DeliveryAreaBean bean = new DeliveryAreaBean();

        bean.setId(entity.getId());
        bean.setDeliveryFees(entity.getDeliveryFees());
        bean.setDeliverInMinutes(entity.getDeliverInMinutes());

        if (entity.getBranch() != null) {
            bean.setBranchId(entity.getBranch().getId());

            bean.setBranchName(
                    LANG_AR.equals(lang)
                            ? entity.getBranch().getNameAr()
                            : entity.getBranch().getNameEn()
            );
        }

        if (entity.getArea() != null) {
            bean.setAreaId(entity.getArea().getId());

            bean.setAreaName(
                    LANG_AR.equals(lang)
                            ? entity.getArea().getNameAr()
                            : entity.getArea().getNameEn()
            );
        }

        return bean;
    }

    @Override
    public DeliveryArea transformFromBeanToEntity(
            DeliveryAreaBean bean
    ) {

        if (bean == null) {
            return null;
        }

        DeliveryArea entity = new DeliveryArea();

        entity.setDeliveryFees(bean.getDeliveryFees());
        entity.setDeliverInMinutes(bean.getDeliverInMinutes());

        return entity;
    }
}
