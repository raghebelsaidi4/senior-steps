
package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;

import net.senior.common.bean.AddressBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.spring.dal.entity.ConsumerAddress;

@Component
public class AddressTransformer
        implements CommonTransformer<ConsumerAddress, AddressBean>,
        SeniorConstant {

    @Override
    public AddressBean transformFromEntityToBean(
            ConsumerAddress entity,
            String lang
    ) {

        if (entity == null) {
            return null;
        }

        AddressBean bean = new AddressBean();

        bean.setId(entity.getId());
        bean.setStreet(entity.getStreet());
        bean.setBuilding(entity.getBuilding());
        bean.setFlat(entity.getFlat());
        bean.setFloor(entity.getFloor());
        bean.setLandmark(entity.getLandmark());
        bean.setLat(entity.getLat());
        bean.setLng(entity.getLng());
        bean.setActive(entity.getActive());
        bean.setLabel(entity.getLabel());

        if (entity.getCity() != null) {

            bean.setCityId(entity.getCity().getId());

            bean.setCityName(
                    LANG_AR.equals(lang)
                            ? entity.getCity().getNameAr()
                            : entity.getCity().getNameEn()
            );
        }

        if (entity.getConsumer() != null) {
            bean.setConsumerId(entity.getConsumer().getId());
        }

        return bean;
    }

    @Override
    public ConsumerAddress transformFromBeanToEntity(
            AddressBean bean
    ) {

        if (bean == null) {
            return null;
        }

        ConsumerAddress entity = new ConsumerAddress();

        entity.setStreet(bean.getStreet());
        entity.setBuilding(bean.getBuilding());
        entity.setFlat(bean.getFlat());
        entity.setFloor(bean.getFloor());
        entity.setLandmark(bean.getLandmark());
        entity.setLat(bean.getLat());
        entity.setLng(bean.getLng());
        entity.setActive(bean.getActive());
        entity.setLabel(bean.getLabel());

        // City and Consumer are resolved by AddressManager.

        return entity;
    }
}
