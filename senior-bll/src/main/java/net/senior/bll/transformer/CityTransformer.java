package net.senior.bll.transformer;

import net.senior.common.bean.CityBean;
import net.senior.dal.annotation.City;

public class CityTransformer {

    public CityBean transformEntity(City cityEntity, String lang) {
        CityBean cityBean = new CityBean();
        cityBean.setNameAr(cityEntity.getNameAr());
        cityBean.setNameEn(cityEntity.getNameEn());
        if (lang.equals("AR")) {
            cityBean.setNameEn(cityEntity.getNameAr());
        }else  {
            cityBean.setNameAr(cityEntity.getNameEn());
        }
        return cityBean;
    }
}
