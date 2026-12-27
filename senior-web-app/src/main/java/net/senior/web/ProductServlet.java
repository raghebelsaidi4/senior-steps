package net.senior.web;

import net.senior.common.bean.ProductBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/products")
public class ProductServlet extends BaseCrudServlet<ProductBean> {
    public ProductServlet() { super("products", "providerId"); }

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
