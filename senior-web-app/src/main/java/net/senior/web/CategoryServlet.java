package net.senior.web;

import net.senior.common.bean.CategoryBean;
import javax.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/categories")
public class CategoryServlet extends BaseCrudServlet<CategoryBean> {
    public CategoryServlet() { super("categories", "providerId"); }

    @Override protected CategoryBean newBean() { return new CategoryBean(); }

    @Override protected List<CategoryBean> list(Integer owner, String lang) { return gateway.findAllCategories(owner, lang); }

    @Override protected CategoryBean find(Integer id, Integer owner, String lang) { return gateway.findCategoryById(id, owner, lang); }

    @Override protected void save(CategoryBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addCategory(bean, owner, lang);
        else gateway.updateCategory(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteCategory(id, owner); }
}
