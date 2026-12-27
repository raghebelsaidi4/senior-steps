package net.senior.dal.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import java.util.function.Function;

public class HibernateConnectionManager {

    private static volatile SessionFactory sessionFactory;

    private HibernateConnectionManager() {
    }

    // Singleton SessionFactory
    public static SessionFactory getSessionFactory() {

        if (sessionFactory == null) {

            synchronized (HibernateConnectionManager.class) {

                if (sessionFactory == null) {
                    buildSessionFactory();
                }
            }
        }

        return sessionFactory;
    }

    private static void buildSessionFactory() {

        StandardServiceRegistry registry = null;

        try {

            registry = new StandardServiceRegistryBuilder()
                    .configure("hibernate.cfg.xml")
                    .build();

            MetadataSources sources = new MetadataSources(registry);

            Metadata metadata = sources.getMetadataBuilder()
                    .build();

            sessionFactory = metadata.getSessionFactoryBuilder()
                    .build();

        } catch (Exception e) {

            if (registry != null) {
                StandardServiceRegistryBuilder.destroy(registry);
            }

            throw new ExceptionInInitializerError(e);
        }
    }

    // Get current thread-bound session
    public static Session getCurrentSession() {
        return getSessionFactory().getCurrentSession();
    }

    // Open independent session
    public static Session openSession() {
        return getSessionFactory().openSession();
    }

    // Begin transaction
    public static void beginTransaction() {

        getCurrentSession()
                .beginTransaction();
    }

    // Commit transaction
    public static void commitTransaction() {

        getCurrentSession()
                .getTransaction()
                .commit();
    }

    // Rollback transaction
    public static void rollbackTransaction() {

        Transaction transaction = getCurrentSession()
                .getTransaction();

        if (transaction.isActive()) {
            transaction.rollback();
        }
    }

    // Check transaction status
    public static boolean isActiveTransaction() {

        Session session = getCurrentSession();

        return session.getTransaction().isActive();
    }

    // Execute operation inside transaction
    public static <T> T executeInTransaction(
            Function<Session, T> operation) {

        Session session = getCurrentSession();

        Transaction transaction = session.beginTransaction();

        try {

            T result = operation.apply(session);

            transaction.commit();

            return result;

        } catch (RuntimeException | Error e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw e;
        }
    }
}
