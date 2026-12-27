package net.senior.spring.dal;

import net.senior.spring.dal.entity.City;
import net.senior.spring.dal.repository.CityRepository;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        try (ClassPathXmlApplicationContext context =
//                     new ClassPathXmlApplicationContext("dal-spring-context.xml")) {
//            CityRepository cityRepo = context.getBean("cityRepo", CityRepository.class);
//            if (cityRepo.findByNameEn("Cairo") == null) {
//                cityRepo.add(new City("Al Qahira", "Cairo"));
//            }
//            cityRepo.findAll().forEach(c -> System.out.println(c.getId() + " " + c.getNameEn()));
//        }
    }
}
