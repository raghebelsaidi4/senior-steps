package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;

import net.senior.common.bean.ProductBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.spring.dal.entity.Product;

@Component
public class ProductTransformer
        implements CommonTransformer<Product, ProductBean>, SeniorConstant {

    @Override
    public ProductBean transformFromEntityToBean(Product entity, String lang) {

        if (entity == null) {
            return null;
        }

        ProductBean bean = new ProductBean();

        bean.setId(entity.getId());
        bean.setNameAr(entity.getNameAr());
        bean.setNameEn(entity.getNameEn());
        bean.setDescriptionAr(entity.getDescriptionAr());
        bean.setDescriptionEn(entity.getDescriptionEn());
        bean.setPrice(entity.getPrice());
        bean.setActive(entity.getActive());
        bean.setImagePath(entity.getImagePath());

        if (entity.getCategory() != null) {
            bean.setCategoryId(entity.getCategory().getId());
            bean.setCategoryName(
                    LANG_AR.equals(lang)
                            ? entity.getCategory().getNameAr()
                            : entity.getCategory().getNameEn()
            );
        }

        if (LANG_AR.equals(lang)) {
            bean.setName(entity.getNameAr());
            bean.setDescription(entity.getDescriptionAr());
        } else {
            bean.setName(entity.getNameEn());
            bean.setDescription(entity.getDescriptionEn());
        }

        return bean;
    }

    @Override
    public Product transformFromBeanToEntity(ProductBean bean) {

        if (bean == null) {
            return null;
        }

        Product entity = new Product();

        entity.setNameAr(bean.getNameAr());
        entity.setNameEn(bean.getNameEn());
        entity.setDescriptionAr(bean.getDescriptionAr());
        entity.setDescriptionEn(bean.getDescriptionEn());
        entity.setPrice(bean.getPrice());
        entity.setActive(bean.getActive());
        entity.setImagePath(bean.getImagePath());

        return entity;
    }
}