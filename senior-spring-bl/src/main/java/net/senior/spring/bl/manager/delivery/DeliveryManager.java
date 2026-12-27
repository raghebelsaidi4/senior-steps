package net.senior.spring.bl.manager.delivery;

import net.senior.common.bean.DeliveryAreaBean;

import java.util.List;

public interface DeliveryManager {

    // Add delivery coverage to a branch
    DeliveryAreaBean addDeliveryArea(
            DeliveryAreaBean bean,
            Integer providerId,
            String lang
    );

    // Update delivery coverage
    DeliveryAreaBean updateDeliveryArea(
            DeliveryAreaBean bean,
            Integer providerId,
            String lang
    );

    // Delete delivery coverage
    void deleteDeliveryArea(
            Integer deliveryAreaId,
            Integer providerId
    );

    // Find operations
    DeliveryAreaBean findDeliveryAreaById(
            Integer deliveryAreaId,
            Integer providerId,
            String lang
    );

    List<DeliveryAreaBean> findDeliveryAreasByBranch(
            Integer branchId,
            Integer providerId,
            String lang
    );

    List<DeliveryAreaBean> findDeliveryAreasByArea(
            Integer areaId,
            Integer providerId,
            String lang
    );

    // List all delivery areas owned by provider
    List<DeliveryAreaBean> findAllDeliveryAreas(
            Integer providerId,
            String lang
    );

    // Statistics
    Long countDeliveryAreas(Integer providerId);

    Long countDeliveryAreasByBranch(
            Integer branchId,
            Integer providerId
    );
}
