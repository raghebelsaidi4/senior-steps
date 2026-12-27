package net.senior.bll;

import net.senior.bll.manager.lookup.LookupsManager;
import net.senior.bll.manager.menu.MenuManager;
import net.senior.bll.manager.lookup.LookupsManagerImpl;
import net.senior.bll.manager.menu.MenuManagerImpl;
import net.senior.common.bean.CityBean;
import net.senior.common.bean.ProductBean;

import java.util.List;

// Delegate class
public class SeniorBLGateway {
    private final MenuManager menuManager = new MenuManagerImpl();
    private final LookupsManager lookupsManager = new LookupsManagerImpl();

//    public ProductBean addProduct(ProductBean productBean) {
//        return menuManager.addProduct(productBean);
//    }

    public CityBean addCity(CityBean cityBean) {
        return lookupsManager.addCity(cityBean);
    }

    public List<CityBean> findAllCities() {
        return lookupsManager.findAllCities();
    }

}
