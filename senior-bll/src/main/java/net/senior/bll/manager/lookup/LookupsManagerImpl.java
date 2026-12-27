package net.senior.bll.manager.lookup;

import net.senior.bll.exception.DuplicateResourceException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;

import net.senior.bll.transformer.AreaTransformer;
import net.senior.bll.transformer.CityTransformer;

import net.senior.common.bean.AreaBean;
import net.senior.common.bean.CityBean;
import net.senior.common.constant.SeniorConstant;

import net.senior.dal.annotation.Area;
import net.senior.dal.annotation.City;

import net.senior.dal.repository.AreaRepository;
import net.senior.dal.repository.CityRepository;

import net.senior.dal.util.HibernateConnectionManager;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LookupsManagerImpl
        implements LookupsManager, SeniorConstant {

    private final CityTransformer cityTransformer;
    private final AreaTransformer areaTransformer;

    private final CityRepository cityRepository;
    private final AreaRepository areaRepository;

    public LookupsManagerImpl() {
        this(
                new CityTransformer(),
                new AreaTransformer(),
                new CityRepository(),
                new AreaRepository()
        );
    }

    public LookupsManagerImpl(
            CityTransformer cityTransformer,
            AreaTransformer areaTransformer,
            CityRepository cityRepository,
            AreaRepository areaRepository
    ) {
        this.cityTransformer = cityTransformer;
        this.areaTransformer = areaTransformer;
        this.cityRepository = cityRepository;
        this.areaRepository = areaRepository;
    }


    // =========================================================
    // CITY OPERATIONS
    // =========================================================

    @Override
    public CityBean addCity(CityBean cityBean) {
        return addCity(cityBean, LANG_AR);
    }

    @Override
    public CityBean addCity(CityBean cityBean, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateCity(cityBean);
            validateLanguage(lang);

            String nameAr = normalize(cityBean.getNameAr());
            String nameEn = normalize(cityBean.getNameEn());

            validateUniqueCityNames(nameAr, nameEn, null);

            CityBean normalizedBean = new CityBean();
            normalizedBean.setNameAr(nameAr);
            normalizedBean.setNameEn(nameEn);

            City city = cityTransformer
                    .transformFromBeanToEntity(normalizedBean);

            City savedCity = cityRepository.add(city);

            return cityTransformer.transformFromEntityToBean(
                    savedCity,
                    lang
            );
        });
    }

    @Override
    public CityBean updateCity(CityBean cityBean, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateCityForUpdate(cityBean);
            validateLanguage(lang);

            City existingCity = cityRepository.findById(cityBean.getId());

            if (existingCity == null) {
                throw new ResourceNotFoundException(
                        "City not found: " + cityBean.getId()
                );
            }

            String nameAr = normalize(cityBean.getNameAr());
            String nameEn = normalize(cityBean.getNameEn());

            validateUniqueCityNames(
                    nameAr,
                    nameEn,
                    existingCity.getId()
            );

            existingCity.setNameAr(nameAr);
            existingCity.setNameEn(nameEn);

            City updatedCity = cityRepository.update(existingCity);

            return cityTransformer.transformFromEntityToBean(
                    updatedCity,
                    lang
            );
        });
    }

    @Override
    public void deleteCity(Integer cityId) {

        HibernateConnectionManager.executeInTransaction(session -> {

            validateId(cityId, "City ID");

            City city = cityRepository.findById(cityId);

            if (city == null) {
                throw new ResourceNotFoundException(
                        "City not found: " + cityId
                );
            }

            if (!city.getAreas().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete a city that contains areas"
                );
            }

            if (!city.getConsumerAddresses().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete a city referenced by consumer addresses"
                );
            }

            cityRepository.delete(cityId);

            return null;
        });
    }

    @Override
    public CityBean findCityById(Integer cityId, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateId(cityId, "City ID");
            validateLanguage(lang);

            City city = cityRepository.findById(cityId);

            if (city == null) {
                throw new ResourceNotFoundException(
                        "City not found: " + cityId
                );
            }

            return cityTransformer.transformFromEntityToBean(city, lang);
        });
    }

    @Override
    public List<CityBean> findAllCities() {
        return findAllCities(LANG_AR);
    }

    @Override
    public List<CityBean> findAllCities(String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);

            List<City> cities = cityRepository.findAllOrderByNameEn();

            return transformCities(cities, lang);
        });
    }

    @Override
    public List<CityBean> searchCities(String keyword, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateKeyword(keyword);
            validateLanguage(lang);

            String normalizedKeyword = normalize(keyword);

            Map<Integer, City> uniqueCities = new LinkedHashMap<>();

            for (City city : cityRepository.searchByNameAr(normalizedKeyword)) {
                uniqueCities.put(city.getId(), city);
            }

            for (City city : cityRepository.searchByNameEn(normalizedKeyword)) {
                uniqueCities.put(city.getId(), city);
            }

            return transformCities(
                    new ArrayList<>(uniqueCities.values()),
                    lang
            );
        });
    }

    @Override
    public Long countCities() {

        return HibernateConnectionManager.executeInTransaction(
                session -> cityRepository.count()
        );
    }


    // =========================================================
    // AREA OPERATIONS
    // =========================================================

    @Override
    public AreaBean addArea(AreaBean areaBean, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateArea(areaBean);
            validateLanguage(lang);

            City city = findRequiredCity(areaBean.getCityId());

            String nameAr = normalize(areaBean.getNameAr());
            String nameEn = normalize(areaBean.getNameEn());

            validateUniqueAreaNames(
                    nameAr,
                    nameEn,
                    city.getId(),
                    null
            );

            AreaBean normalizedBean = new AreaBean();
            normalizedBean.setNameAr(nameAr);
            normalizedBean.setNameEn(nameEn);

            Area area = areaTransformer
                    .transformFromBeanToEntity(normalizedBean);

            area.setCity(city);

            Area savedArea = areaRepository.add(area);

            return areaTransformer.transformFromEntityToBean(
                    savedArea,
                    lang
            );
        });
    }

    @Override
    public AreaBean updateArea(AreaBean areaBean, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateAreaForUpdate(areaBean);
            validateLanguage(lang);

            Area existingArea = areaRepository.findById(areaBean.getId());

            if (existingArea == null) {
                throw new ResourceNotFoundException(
                        "Area not found: " + areaBean.getId()
                );
            }

            City targetCity = findRequiredCity(areaBean.getCityId());

            String nameAr = normalize(areaBean.getNameAr());
            String nameEn = normalize(areaBean.getNameEn());

            validateUniqueAreaNames(
                    nameAr,
                    nameEn,
                    targetCity.getId(),
                    existingArea.getId()
            );

            existingArea.setNameAr(nameAr);
            existingArea.setNameEn(nameEn);
            existingArea.setCity(targetCity);

            Area updatedArea = areaRepository.update(existingArea);

            return areaTransformer.transformFromEntityToBean(
                    updatedArea,
                    lang
            );
        });
    }

    @Override
    public void deleteArea(Integer areaId) {

        HibernateConnectionManager.executeInTransaction(session -> {

            validateId(areaId, "Area ID");

            Area area = areaRepository.findById(areaId);

            if (area == null) {
                throw new ResourceNotFoundException(
                        "Area not found: " + areaId
                );
            }

            if (!area.getBranches().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete an area referenced by branches"
                );
            }

            if (!area.getDeliveryAreas().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete an area referenced by delivery areas"
                );
            }

            if (!area.getOrders().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete an area referenced by orders"
                );
            }

            areaRepository.delete(areaId);

            return null;
        });
    }

    @Override
    public AreaBean findAreaById(Integer areaId, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateId(areaId, "Area ID");
            validateLanguage(lang);

            Area area = areaRepository.findById(areaId);

            if (area == null) {
                throw new ResourceNotFoundException(
                        "Area not found: " + areaId
                );
            }

            return areaTransformer.transformFromEntityToBean(area, lang);
        });
    }

    @Override
    public List<AreaBean> findAllAreas(String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateLanguage(lang);

            List<Area> areas = areaRepository.findAllOrderByNameEn();

            return transformAreas(areas, lang);
        });
    }

    @Override
    public List<AreaBean> findAreasByCity(Integer cityId, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateId(cityId, "City ID");
            validateLanguage(lang);

            City city = findRequiredCity(cityId);

            List<Area> areas = areaRepository.findByCity(city);

            return transformAreas(areas, lang);
        });
    }

    @Override
    public List<AreaBean> searchAreas(String keyword, String lang) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateKeyword(keyword);
            validateLanguage(lang);

            String normalizedKeyword = normalize(keyword);

            Map<Integer, Area> uniqueAreas = new LinkedHashMap<>();

            for (Area area : areaRepository.searchByNameAr(normalizedKeyword)) {
                uniqueAreas.put(area.getId(), area);
            }

            for (Area area : areaRepository.searchByNameEn(normalizedKeyword)) {
                uniqueAreas.put(area.getId(), area);
            }

            return transformAreas(
                    new ArrayList<>(uniqueAreas.values()),
                    lang
            );
        });
    }

    @Override
    public Long countAreas() {

        return HibernateConnectionManager.executeInTransaction(
                session -> areaRepository.count()
        );
    }

    @Override
    public Long countAreasByCity(Integer cityId) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateId(cityId, "City ID");

            findRequiredCity(cityId);

            return areaRepository.countByCityId(cityId);
        });
    }


    // =========================================================
    // VALIDATION AND HELPER METHODS
    // =========================================================

    private void validateCity(CityBean cityBean) {

        if (cityBean == null) {
            throw new ValidationException("City data cannot be null");
        }

        if (cityBean.getNameAr() == null
                || cityBean.getNameAr().isBlank()) {
            throw new ValidationException(
                    "Arabic city name is required"
            );
        }

        if (cityBean.getNameEn() == null
                || cityBean.getNameEn().isBlank()) {
            throw new ValidationException(
                    "English city name is required"
            );
        }
    }

    private void validateCityForUpdate(CityBean cityBean) {

        validateCity(cityBean);

        validateId(cityBean.getId(), "City ID");
    }

    private void validateArea(AreaBean areaBean) {

        if (areaBean == null) {
            throw new ValidationException("Area data cannot be null");
        }

        if (areaBean.getNameAr() == null
                || areaBean.getNameAr().isBlank()) {
            throw new ValidationException(
                    "Arabic area name is required"
            );
        }

        if (areaBean.getNameEn() == null
                || areaBean.getNameEn().isBlank()) {
            throw new ValidationException(
                    "English area name is required"
            );
        }

        validateId(areaBean.getCityId(), "City ID");
    }

    private void validateAreaForUpdate(AreaBean areaBean) {

        validateArea(areaBean);

        validateId(areaBean.getId(), "Area ID");
    }

    private void validateUniqueCityNames(
            String nameAr,
            String nameEn,
            Integer excludedCityId
    ) {

        City arabicMatch = cityRepository.findByNameAr(nameAr);

        if (arabicMatch != null
                && !arabicMatch.getId().equals(excludedCityId)) {

            throw new DuplicateResourceException(
                    "Arabic city name already exists"
            );
        }

        City englishMatch = cityRepository.findByNameEn(nameEn);

        if (englishMatch != null
                && !englishMatch.getId().equals(excludedCityId)) {

            throw new DuplicateResourceException(
                    "English city name already exists"
            );
        }
    }

    private void validateUniqueAreaNames(
            String nameAr,
            String nameEn,
            Integer cityId,
            Integer excludedAreaId
    ) {

        Area arabicMatch =
                areaRepository.findByNameArAndCityId(nameAr, cityId);

        if (arabicMatch != null
                && !arabicMatch.getId().equals(excludedAreaId)) {

            throw new DuplicateResourceException(
                    "Arabic area name already exists in this city"
            );
        }

        Area englishMatch =
                areaRepository.findByNameEnAndCityId(nameEn, cityId);

        if (englishMatch != null
                && !englishMatch.getId().equals(excludedAreaId)) {

            throw new DuplicateResourceException(
                    "English area name already exists in this city"
            );
        }
    }

    private City findRequiredCity(Integer cityId) {

        City city = cityRepository.findById(cityId);

        if (city == null) {
            throw new ResourceNotFoundException(
                    "City not found: " + cityId
            );
        }

        return city;
    }

    private void validateId(Integer id, String fieldName) {

        if (id == null || id <= 0) {
            throw new ValidationException(
                    fieldName + " must be a positive number"
            );
        }
    }

    private void validateKeyword(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            throw new ValidationException(
                    "Search keyword cannot be empty"
            );
        }
    }

    private void validateLanguage(String lang) {

        if (!LANG_AR.equals(lang) && !LANG_EN.equals(lang)) {
            throw new ValidationException(
                    "Unsupported language: " + lang
            );
        }
    }

    private String normalize(String value) {
        return value.trim();
    }

    private List<CityBean> transformCities(
            List<City> cities,
            String lang
    ) {

        List<CityBean> beans = new ArrayList<>();

        for (City city : cities) {
            beans.add(
                    cityTransformer.transformFromEntityToBean(city, lang)
            );
        }

        return beans;
    }

    private List<AreaBean> transformAreas(
            List<Area> areas,
            String lang
    ) {

        List<AreaBean> beans = new ArrayList<>();

        for (Area area : areas) {
            beans.add(
                    areaTransformer.transformFromEntityToBean(area, lang)
            );
        }

        return beans;
    }
}
