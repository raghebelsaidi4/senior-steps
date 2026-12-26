package net.senior.dal;

import net.senior.dal.util.HibernateConnectionManager;
import org.hibernate.Session;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Session session = HibernateConnectionManager.getSessionFactory().openSession();



        session.close();
    }
}
