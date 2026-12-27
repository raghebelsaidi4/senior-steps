package net.senior.spring.bl.manager.category;

import net.senior.common.bean.CategoryBean;

import java.util.List;

public interface CategoryManager {

    // Create
    CategoryBean addCategory(
            CategoryBean categoryBean,
            Integer providerId,
            String lang
    );

    // Update
    CategoryBean updateCategory(
            CategoryBean categoryBean,
            Integer providerId,
            String lang
    );

    // Delete
    void deleteCategory(Integer categoryId, Integer providerId);

    // Find
    CategoryBean findCategoryById(
            Integer categoryId,
            Integer providerId,
            String lang
    );

    // Retrieve
    List<CategoryBean> findAllCategories(
            Integer providerId,
            String lang
    );

    // Search
    List<CategoryBean> searchCategories(
            String keyword,
            Integer providerId,
            String lang
    );

    // Count
    Long countCategories(Integer providerId);
}