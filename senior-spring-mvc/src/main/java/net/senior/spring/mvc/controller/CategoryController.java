package net.senior.spring.mvc.controller;

import net.senior.common.bean.CategoryBean;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/categories")
public class CategoryController extends CrudController<CategoryBean> {
    public CategoryController() { super("categories", "providerId"); }

    @Override protected CategoryBean newBean() { return new CategoryBean(); }

    @Override protected List<CategoryBean> list(Integer owner, String lang) { return gateway.findAllCategories(owner, lang); }

    @Override protected CategoryBean find(Integer id, Integer owner, String lang) { return gateway.findCategoryById(id, owner, lang); }

    @Override protected void save(CategoryBean bean, boolean isNew, Integer owner, String lang) {
        if (isNew) gateway.addCategory(bean, owner, lang);
        else gateway.updateCategory(bean, owner, lang);
    }

    @Override protected void delete(Integer id, Integer owner) { gateway.deleteCategory(id, owner); }
}
