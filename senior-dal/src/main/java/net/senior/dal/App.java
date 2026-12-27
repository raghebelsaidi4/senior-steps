package net.senior.dal;

import net.senior.dal.annotation.Area;
import net.senior.dal.annotation.City;
import net.senior.dal.repository.CityRepository;
import net.senior.dal.util.HibernateConnectionManager;
import org.hibernate.Session;
import org.hibernate.Transaction;
import static net.senior.dal.util.HibernateConnectionManager.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
//        try (Session session = openSession()) {
//
//            beginTransaction();
//            System.out.println("START");
//
//            City city = new City("Giza Ar","Giza En");
//            //city.setNameAr("Alex Ar");
//            //city.setNameEn("Alex En");
//            //session.save(city);
//            // session.delete(city);
//
//            //System.out.println(city.getId());
//
////            City getCity = session.get(City.class, 1);
////            System.out.println("GET_CITY = " + getCity);
////            City loadCity = session.load(City.class, 1);
////            System.out.println("LOAD_CITY = " + loadCity.getNameAr());
////
////            City findCity = session.find(City.class, 6);
////            System.out.println("FIND_CITY = " + findCity.getNameAr());
//
//            // cascading
//            Set<Area> areas = new HashSet<>();
//            areas.add(new Area(city,"Maddi Ar","Maddi En"));
//            areas.add(new Area(city,"Nasr City Ar","Nasr City En"));
//            areas.add(new Area(city,"Helopolis Ar","Helopolis En"));
//
////            city.setAreas(areas);
////            session.persist(city);
//
//            // use merge
//            city.setId(60);
//            session.merge(city);
//
//
//
//
////            commitTransaction();
//
//        } catch (Exception e) {
//            System.out.println("ERROR: " + e.getMessage());
//            //Transaction currentTransaction = HibernateConnectionManager.getSessionFactory().
//                    //getCurrentSession().
//                    //getTransaction();
//
//            if (isActiveTransaction()){
//                rollbackTransaction();
//            }
//        }finally {
//            System.out.println("END");
//        }
        CityRepository cityRepository = new CityRepository();

        City city = new City();
        city.setNameAr("القاهرة");
        city.setNameEn("Cairo");

        Integer cityId = HibernateConnectionManager.executeInTransaction(
                session -> {

                    City savedCity = cityRepository.add(city);

                    return savedCity.getId();
                }
        );

        System.out.println("Saved City ID: " + cityId);
    }
}
