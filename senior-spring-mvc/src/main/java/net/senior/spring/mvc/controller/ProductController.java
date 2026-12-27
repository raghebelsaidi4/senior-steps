package net.senior.spring.mvc.controller;

import net.senior.common.bean.ProductBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/products")
public class ProductController extends CrudController<ProductBean> {
    public ProductController() { super("products", "providerId"); }

    @Override protected ProductBean newBean() { return new ProductBean(); }

    @Override protected List<ProductBean> list(Integer owner, String lang) { return gateway.findAllProducts(owner, lang); }

    @Override protected ProductBean find(Integer id, Integer owner, String lang) { return gateway.findProductById(id, owner, lang); }

    @Override protected void save(ProductBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addProduct(bean, owner, lang);
        else gateway.updateProduct(bean, owner, lang);
    }

    @Override protected void other(String action, Integer id, Integer owner, String lang) {
        if ("activate".equals(action)) gateway.activateProduct(id, owner, lang);
        else if ("deactivate".equals(action)) gateway.deactivateProduct(id, owner, lang);
    }
}
