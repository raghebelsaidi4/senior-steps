package net.senior.spring.bl.manager.address;

import net.senior.common.bean.AddressBean;

import java.util.List;

public interface AddressManager {

    // Create
    AddressBean addAddress(
            AddressBean bean,
            Integer consumerId,
            String lang
    );

    // Update
    AddressBean updateAddress(
            AddressBean bean,
            Integer consumerId,
            String lang
    );

    // Delete
    void deleteAddress(
            Integer addressId,
            Integer consumerId
    );

    // Find
    AddressBean findAddressById(
            Integer addressId,
            Integer consumerId,
            String lang
    );

    AddressBean findAddressByLabel(
            String label,
            Integer consumerId,
            String lang
    );

    // Lists
    List<AddressBean> findAllAddresses(
            Integer consumerId,
            String lang
    );

    List<AddressBean> findActiveAddresses(
            Integer consumerId,
            String lang
    );

    List<AddressBean> findInactiveAddresses(
            Integer consumerId,
            String lang
    );

    List<AddressBean> findAddressesByCity(
            Integer cityId,
            Integer consumerId,
            String lang
    );

    // Search
    List<AddressBean> searchAddressesByStreet(
            String street,
            Integer consumerId,
            String lang
    );

    List<AddressBean> searchAddressesByLandmark(
            String landmark,
            Integer consumerId,
            String lang
    );

    // Status
    AddressBean updateAddressStatus(
            Integer addressId,
            Integer consumerId,
            Boolean active,
            String lang
    );

    // Statistics
    Long countAddresses(Integer consumerId);
}
