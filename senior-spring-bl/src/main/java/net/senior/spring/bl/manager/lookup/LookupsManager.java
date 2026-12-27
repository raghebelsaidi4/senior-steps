
package net.senior.spring.bl.manager.lookup;

import net.senior.common.bean.AreaBean;
import net.senior.common.bean.CityBean;

import java.util.List;

public interface LookupsManager {

    // ==================== City ====================

    CityBean addCity(CityBean cityBean);

    CityBean addCity(CityBean cityBean, String lang);

    CityBean updateCity(CityBean cityBean, String lang);

    void deleteCity(Integer cityId);

    CityBean findCityById(Integer cityId, String lang);

    List<CityBean> findAllCities();

    List<CityBean> findAllCities(String lang);

    List<CityBean> searchCities(String keyword, String lang);

    Long countCities();


    // ==================== Area ====================

    AreaBean addArea(AreaBean areaBean, String lang);

    AreaBean updateArea(AreaBean areaBean, String lang);

    void deleteArea(Integer areaId);

    AreaBean findAreaById(Integer areaId, String lang);

    List<AreaBean> findAllAreas(String lang);

    List<AreaBean> findAreasByCity(Integer cityId, String lang);

    List<AreaBean> searchAreas(String keyword, String lang);

    Long countAreas();

    Long countAreasByCity(Integer cityId);
}
