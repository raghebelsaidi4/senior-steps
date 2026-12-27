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
        ApplicationContext context = new ClassPathXmlApplicationContext("dal-spring-context.xml");

        CityRepository cityRepo = context.getBean("cityRepo", CityRepository.class);

        City city = new City();
    }
}
