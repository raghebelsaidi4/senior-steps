package net.senior.bll.manager.impl;

import net.senior.bll.exception.DuplicateResourceException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.manager.LookupsManager;
import net.senior.bll.transformer.CityTransformer;
import net.senior.common.bean.CityBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.dal.annotation.City;
import net.senior.dal.repository.CityRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.util.ArrayList;
import java.util.List;

public class LookupsManagerImpl implements LookupsManager {

    private final CityTransformer cityTransformer;
    private final CityRepository cityRepository;

    public LookupsManagerImpl() {
        this(new CityTransformer(), new CityRepository());
    }

    public LookupsManagerImpl(CityTransformer cityTransformer, CityRepository cityRepository) {
        this.cityTransformer = cityTransformer;
        this.cityRepository = cityRepository;
    }


    @Override
    public CityBean addCity(CityBean cityBean) {

        return HibernateConnectionManager.executeInTransaction(session -> {

            validateCity(cityBean);

            String nameAr = cityBean.getNameAr().trim();
            String nameEn = cityBean.getNameEn().trim();

            if (cityRepository.findByNameAr(nameAr) != null) {
                throw new DuplicateResourceException(
                        "Arabic city name already exists"
                );
            }

            if (cityRepository.findByNameEn(nameEn) != null) {
                throw new DuplicateResourceException(
                        "English city name already exists"
                );
            }

            CityBean normalizedBean = new CityBean();
            normalizedBean.setNameAr(nameAr);
            normalizedBean.setNameEn(nameEn);

            City cityEntity =
                    cityTransformer.transformFromBeanToEntity(normalizedBean);

            City savedCity = cityRepository.add(cityEntity);

            return cityTransformer.transformFromEntityToBean(
                    savedCity,
                    SeniorConstant.LANG_AR
            );
        });
    }


    @Override
    public List<CityBean> findAllCities() {

        return HibernateConnectionManager.executeInTransaction(session -> {

            List<City> cities = cityRepository.findAll();

            List<CityBean> cityBeans = new ArrayList<>();

            for (City city : cities) {
                CityBean cityBean =
                        cityTransformer.transformFromEntityToBean(
                                city,
                                SeniorConstant.LANG_AR
                        );

                cityBeans.add(cityBean);
            }

            return cityBeans;
        });
    }

    private void validateCity(CityBean cityBean) {

        if (cityBean == null) {
            throw new ValidationException(
                    "City data cannot be null"
            );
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
}