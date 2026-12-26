package net.senior.bll;

import net.senior.bll.manager.MenuManager;
import net.senior.bll.manager.impl.MenuManagerImpl;
import net.senior.common.bean.ProductBean;

// Delegate class
public class SeniorBLGateway {
    private MenuManager menuManager = new MenuManagerImpl();

    public ProductBean addProduct(ProductBean productBean) {
        return menuManager.addProduct(productBean);
    }

}
