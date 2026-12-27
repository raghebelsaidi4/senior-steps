
package net.senior.spring.bl.manager.menu;

import net.senior.common.bean.ProductBean;

import java.util.List;

public interface MenuManager {

    ProductBean addProduct(
            ProductBean productBean,
            Integer providerId,
            String lang
    );

    ProductBean updateProduct(
            ProductBean productBean,
            Integer providerId,
            String lang
    );

    ProductBean activateProduct(
            Integer productId,
            Integer providerId,
            String lang
    );

    ProductBean deactivateProduct(
            Integer productId,
            Integer providerId,
            String lang
    );

    ProductBean findProductById(
            Integer productId,
            Integer providerId,
            String lang
    );

    List<ProductBean> findAllProducts(Integer providerId, String lang);


    List<ProductBean> findAllActiveProducts(
            Integer providerId,
            String lang
    );

    List<ProductBean> findProductsByCategory(
            Integer categoryId,
            Integer providerId,
            String lang
    );

    List<ProductBean> findProductsByCategoryAndStatus(
            Integer categoryId,
            Boolean active,
            Integer providerId,
            String lang
    );

    List<ProductBean> findProductsByName(
            String keyword,
            Integer providerId,
            String lang
    );

    List<ProductBean> findProductsByDescription(
            String keyword,
            Integer providerId,
            String lang
    );

    List<ProductBean> findProductsByPriceRange(
            Float minPrice,
            Float maxPrice,
            Integer providerId,
            String lang
    );

    Long countProducts(Integer providerId);

    Long countProductsByCategory(
            Integer categoryId,
            Integer providerId
    );

    Long countProductsByStatus(
            Boolean active,
            Integer providerId
    );
}
