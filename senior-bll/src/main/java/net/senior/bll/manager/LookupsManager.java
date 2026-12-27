package net.senior.bll.manager;

import net.senior.common.bean.CityBean;

import java.util.List;

// lookup data don't change in whole app
public interface LookupsManager {

    public CityBean addCity(CityBean cityBean);
    public List<CityBean> findAllCities();
    //public AreaBean addArea(AreaBean areaBean);
}
