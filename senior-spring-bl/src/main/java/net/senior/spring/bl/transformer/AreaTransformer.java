package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;

import net.senior.common.bean.AreaBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.spring.dal.entity.Area;

@Component
public class AreaTransformer
        implements CommonTransformer<Area, AreaBean>, SeniorConstant {

    @Override
    public AreaBean transformFromEntityToBean(Area entity, String lang) {

        if (entity == null) {
            return null;
        }

        AreaBean bean = new AreaBean();

        bean.setId(entity.getId());
        bean.setNameAr(entity.getNameAr());
        bean.setNameEn(entity.getNameEn());

        bean.setName(
                LANG_AR.equals(lang)
                        ? entity.getNameAr()
                        : entity.getNameEn()
        );

        if (entity.getCity() != null) {

            bean.setCityId(entity.getCity().getId());

            bean.setCityName(
                    LANG_AR.equals(lang)
                            ? entity.getCity().getNameAr()
                            : entity.getCity().getNameEn()
            );
        }

        return bean;
    }

    @Override
    public Area transformFromBeanToEntity(AreaBean bean) {

        if (bean == null) {
            return null;
        }

        Area entity = new Area();

        entity.setNameAr(bean.getNameAr());
        entity.setNameEn(bean.getNameEn());

        return entity;
    }
}
