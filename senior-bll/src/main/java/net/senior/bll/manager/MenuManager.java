package net.senior.bll.manager;

import net.senior.common.bean.ProductBean;
import net.senior.dal.annotation.Product;

// all features about menu
public interface MenuManager {

    public ProductBean addProduct(ProductBean productBean);
}
