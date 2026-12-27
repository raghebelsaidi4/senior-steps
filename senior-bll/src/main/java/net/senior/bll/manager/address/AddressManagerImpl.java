package net.senior.bll.manager.address;

import net.senior.bll.exception.BusinessException;
import net.senior.bll.exception.DuplicateResourceException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.manager.address.AddressManager;
import net.senior.bll.transformer.AddressTransformer;
import net.senior.common.bean.AddressBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.dal.annotation.City;
import net.senior.dal.annotation.Consumer;
import net.senior.dal.annotation.ConsumerAddress;
import net.senior.dal.repository.CityRepository;
import net.senior.dal.repository.ConsumerAddressRepository;
import net.senior.dal.repository.ConsumerRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AddressManagerImpl
        implements AddressManager, SeniorConstant {

    private final ConsumerAddressRepository addressRepository;
    private final ConsumerRepository consumerRepository;
    private final CityRepository cityRepository;
    private final AddressTransformer addressTransformer;

    public AddressManagerImpl(
            ConsumerAddressRepository addressRepository,
            ConsumerRepository consumerRepository,
            CityRepository cityRepository
    ) {
        this.addressRepository = addressRepository;
        this.consumerRepository = consumerRepository;
        this.cityRepository = cityRepository;
        this.addressTransformer = new AddressTransformer();
    }

    // --------------------------------------------------
    // Create
    // --------------------------------------------------

    @Override
    public AddressBean addAddress(
            AddressBean bean,
            Integer consumerId,
            String lang
    ) {

        validateAddress(bean);
        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Consumer consumer = getConsumerById(consumerId);
            City city = getCityById(bean.getCityId());

            validateUniqueLabel(
                    consumerId,
                    bean.getLabel(),
                    null
            );

            ConsumerAddress address =
                    addressTransformer.transformFromBeanToEntity(bean);

            address.setConsumer(consumer);
            address.setCity(city);

            // New addresses are active by default.
            address.setActive(
                    bean.getActive() == null ? true : bean.getActive()
            );

            addressRepository.add(address);

            return toBean(address, lang);
        });
    }

    // --------------------------------------------------
    // Update
    // --------------------------------------------------

    @Override
    public AddressBean updateAddress(
            AddressBean bean,
            Integer consumerId,
            String lang
    ) {

        validateAddress(bean);
        validateId(bean.getId(), "Invalid address ID.");
        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            ConsumerAddress address = getOwnedAddress(
                    bean.getId(),
                    consumerId
            );

            City city = getCityById(bean.getCityId());

            validateUniqueLabel(
                    consumerId,
                    bean.getLabel(),
                    address.getId()
            );

            address.setStreet(normalize(bean.getStreet()));
            address.setBuilding(normalize(bean.getBuilding()));
            address.setFlat(normalize(bean.getFlat()));
            address.setFloor(normalize(bean.getFloor()));
            address.setLandmark(bean.getLandmark().trim());
            address.setLat(bean.getLat());
            address.setLng(bean.getLng());
            address.setLabel(bean.getLabel().trim());
            address.setCity(city);

            // Preserve the current status if no new value was supplied.
            if (bean.getActive() != null) {
                address.setActive(bean.getActive());
            }

            ConsumerAddress updatedAddress =
                    addressRepository.update(address);

            return toBean(updatedAddress, lang);
        });
    }

    // --------------------------------------------------
    // Delete
    // --------------------------------------------------

    @Override
    public void deleteAddress(
            Integer addressId,
            Integer consumerId
    ) {

        validateId(addressId, "Invalid address ID.");
        validateConsumerId(consumerId);

        HibernateConnectionManager.executeInTransaction(session -> {

            ConsumerAddress address = getOwnedAddress(
                    addressId,
                    consumerId
            );

            if (address.getOrders() != null
                    && !address.getOrders().isEmpty()) {

                throw new BusinessException(
                        "Cannot delete an address associated with orders."
                );
            }

            addressRepository.delete(addressId);

            return null;
        });
    }

    // --------------------------------------------------
    // Find
    // --------------------------------------------------

    @Override
    public AddressBean findAddressById(
            Integer addressId,
            Integer consumerId,
            String lang
    ) {

        validateId(addressId, "Invalid address ID.");
        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            ConsumerAddress address = getOwnedAddress(
                    addressId,
                    consumerId
            );

            return toBean(address, lang);
        });
    }

    @Override
    public AddressBean findAddressByLabel(
            String label,
            Integer consumerId,
            String lang
    ) {

        validateRequired(label, "Address label is required.");
        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            ConsumerAddress address =
                    addressRepository.findByConsumerIdAndLabel(
                            consumerId,
                            label.trim()
                    );

            if (address == null) {
                throw new ResourceNotFoundException(
                        "Address not found with label: " + label
                );
            }

            return toBean(address, lang);
        });
    }

    // --------------------------------------------------
    // Lists
    // --------------------------------------------------

    @Override
    public List<AddressBean> findAllAddresses(
            Integer consumerId,
            String lang
    ) {

        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<ConsumerAddress> addresses =
                    addressRepository.findByConsumerId(consumerId);

            return transformAddresses(addresses, lang);
        });
    }

    @Override
    public List<AddressBean> findActiveAddresses(
            Integer consumerId,
            String lang
    ) {

        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<ConsumerAddress> addresses =
                    addressRepository.findActiveByConsumerId(consumerId);

            return transformAddresses(addresses, lang);
        });
    }

    @Override
    public List<AddressBean> findInactiveAddresses(
            Integer consumerId,
            String lang
    ) {

        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<ConsumerAddress> addresses =
                    addressRepository.findByConsumerId(consumerId);

            List<ConsumerAddress> inactiveAddresses = new ArrayList<>();

            for (ConsumerAddress address : addresses) {

                if (!Boolean.TRUE.equals(address.getActive())) {
                    inactiveAddresses.add(address);
                }
            }

            return transformAddresses(inactiveAddresses, lang);
        });
    }

    @Override
    public List<AddressBean> findAddressesByCity(
            Integer cityId,
            Integer consumerId,
            String lang
    ) {

        validateId(cityId, "Invalid city ID.");
        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<ConsumerAddress> addresses =
                    addressRepository.findByCityId(cityId);

            List<ConsumerAddress> result = new ArrayList<>();

            for (ConsumerAddress address : addresses) {

                if (address.getConsumer() != null
                        && consumerId.equals(
                        address.getConsumer().getId()
                )) {

                    result.add(address);
                }
            }

            return transformAddresses(result, lang);
        });
    }

    // --------------------------------------------------
    // Search
    // --------------------------------------------------

    @Override
    public List<AddressBean> searchAddressesByStreet(
            String street,
            Integer consumerId,
            String lang
    ) {

        validateRequired(street, "Street search keyword is required.");
        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<ConsumerAddress> addresses =
                    addressRepository.searchByStreet(street.trim());

            List<ConsumerAddress> result =
                    filterByConsumer(addresses, consumerId);

            return transformAddresses(result, lang);
        });
    }

    @Override
    public List<AddressBean> searchAddressesByLandmark(
            String landmark,
            Integer consumerId,
            String lang
    ) {

        validateRequired(landmark, "Landmark search keyword is required.");
        validateConsumerId(consumerId);
        validateLanguage(lang);

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<ConsumerAddress> addresses =
                    addressRepository.searchByLandmark(landmark.trim());

            List<ConsumerAddress> result =
                    filterByConsumer(addresses, consumerId);

            return transformAddresses(result, lang);
        });
    }

    // --------------------------------------------------
    // Status
    // --------------------------------------------------

    @Override
    public AddressBean updateAddressStatus(
            Integer addressId,
            Integer consumerId,
            Boolean active,
            String lang
    ) {

        validateId(addressId, "Invalid address ID.");
        validateConsumerId(consumerId);
        validateLanguage(lang);

        if (active == null) {
            throw new ValidationException(
                    "Address status is required."
            );
        }

        return HibernateConnectionManager.executeInTransaction(session -> {

            ConsumerAddress address = getOwnedAddress(
                    addressId,
                    consumerId
            );

            address.setActive(active);

            ConsumerAddress updatedAddress =
                    addressRepository.update(address);

            return toBean(updatedAddress, lang);
        });
    }

    // --------------------------------------------------
    // Statistics
    // --------------------------------------------------

    @Override
    public Long countAddresses(Integer consumerId) {

        validateConsumerId(consumerId);

        return HibernateConnectionManager.executeInTransaction(session ->
                addressRepository.countByConsumerId(consumerId)
        );
    }

    // --------------------------------------------------
    // Private Helpers
    // --------------------------------------------------

    private Consumer getConsumerById(Integer consumerId) {

        Consumer consumer = consumerRepository.findById(consumerId);

        if (consumer == null) {
            throw new ResourceNotFoundException(
                    "Consumer not found with ID: " + consumerId
            );
        }

        return consumer;
    }

    private City getCityById(Integer cityId) {

        validateId(cityId, "Invalid city ID.");

        City city = cityRepository.findById(cityId);

        if (city == null) {
            throw new ResourceNotFoundException(
                    "City not found with ID: " + cityId
            );
        }

        return city;
    }

    private ConsumerAddress getOwnedAddress(
            Integer addressId,
            Integer consumerId
    ) {

        ConsumerAddress address = addressRepository.findById(addressId);

        if (address == null) {
            throw new ResourceNotFoundException(
                    "Address not found with ID: " + addressId
            );
        }

        if (address.getConsumer() == null
                || !consumerId.equals(address.getConsumer().getId())) {

            throw new ResourceNotFoundException(
                    "Address not found for this consumer."
            );
        }

        return address;
    }

    private void validateUniqueLabel(
            Integer consumerId,
            String label,
            Integer currentAddressId
    ) {

        ConsumerAddress existing =
                addressRepository.findByConsumerIdAndLabel(
                        consumerId,
                        label.trim()
                );

        if (existing != null
                && !existing.getId().equals(currentAddressId)) {

            throw new DuplicateResourceException(
                    "This address label is already used by the consumer."
            );
        }
    }

    private List<ConsumerAddress> filterByConsumer(
            List<ConsumerAddress> addresses,
            Integer consumerId
    ) {

        List<ConsumerAddress> result = new ArrayList<>();

        if (addresses == null) {
            return result;
        }

        for (ConsumerAddress address : addresses) {

            if (address.getConsumer() != null
                    && consumerId.equals(
                    address.getConsumer().getId()
            )) {

                result.add(address);
            }
        }

        return result;
    }

    private List<AddressBean> transformAddresses(
            List<ConsumerAddress> addresses,
            String lang
    ) {

        List<AddressBean> beans = new ArrayList<>();

        if (addresses == null) {
            return beans;
        }

        for (ConsumerAddress address : addresses) {
            beans.add(toBean(address, lang));
        }

        return beans;
    }

    private AddressBean toBean(
            ConsumerAddress address,
            String lang
    ) {

        return addressTransformer.transformFromEntityToBean(
                address,
                lang
        );
    }

    private void validateAddress(AddressBean bean) {

        if (bean == null) {
            throw new ValidationException(
                    "Address data is required."
            );
        }

        validateRequired(bean.getLandmark(), "Landmark is required.");
        validateRequired(bean.getLabel(), "Address label is required.");

        if (bean.getCityId() == null || bean.getCityId() <= 0) {
            throw new ValidationException(
                    "A valid city ID is required."
            );
        }

        validateCoordinates(bean.getLat(), bean.getLng());

        validateLength(bean.getStreet(), 100, "Street");
        validateLength(bean.getBuilding(), 100, "Building");
        validateLength(bean.getFlat(), 100, "Flat");
        validateLength(bean.getFloor(), 100, "Floor");
        validateLength(bean.getLandmark(), 255, "Landmark");
        validateLength(bean.getLabel(), 45, "Label");
    }

    private void validateCoordinates(
            BigDecimal lat,
            BigDecimal lng
    ) {

        if (lat == null || lng == null) {
            throw new ValidationException(
                    "Latitude and longitude are required."
            );
        }

        if (lat.compareTo(BigDecimal.valueOf(-90)) < 0
                || lat.compareTo(BigDecimal.valueOf(90)) > 0) {

            throw new ValidationException(
                    "Latitude must be between -90 and 90."
            );
        }

        if (lng.compareTo(BigDecimal.valueOf(-180)) < 0
                || lng.compareTo(BigDecimal.valueOf(180)) > 0) {

            throw new ValidationException(
                    "Longitude must be between -180 and 180."
            );
        }
    }

    private void validateLength(
            String value,
            int maxLength,
            String fieldName
    ) {

        if (value != null && value.length() > maxLength) {
            throw new ValidationException(
                    fieldName + " must not exceed "
                            + maxLength + " characters."
            );
        }
    }

    private void validateConsumerId(Integer consumerId) {

        validateId(consumerId, "Invalid consumer ID.");
    }

    private void validateId(Integer id, String message) {

        if (id == null || id <= 0) {
            throw new ValidationException(message);
        }
    }

    private void validateRequired(String value, String message) {

        if (value == null || value.isBlank()) {
            throw new ValidationException(message);
        }
    }

    private void validateLanguage(String lang) {

        if (!LANG_AR.equals(lang) && !LANG_EN.equals(lang)) {
            throw new ValidationException(
                    "Unsupported language. Use ar or en."
            );
        }
    }

    private String normalize(String value) {

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}
