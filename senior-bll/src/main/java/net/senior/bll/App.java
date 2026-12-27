package net.senior.bll;

import net.senior.common.bean.CityBean;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //SeniorBLGateway gateway = new SeniorBLGateway();
        //CityBean city = new CityBean();

        //city.setNameAr("الإسكندرية");
        //city.setNameEn("Alexandria");

        //CityBean savedCity = gateway.addCity(city);

        //System.out.println(savedCity.getNameAr());

        /// //////
        SeniorBLGateway gateway = new SeniorBLGateway();

        List<CityBean> cities = gateway.findAllCities();

        for (CityBean city : cities) {
            System.out.println(city.getNameAr());
        }
    }
}
