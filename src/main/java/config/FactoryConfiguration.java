package config;

import entity.Customer;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Currency;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 3/10/2026 10:37 AM
 * Project: Day-01
 * --------------------------------------------
 **/
// global accessible single instance - singleton

// HibernateUtil
public class FactoryConfiguration {
    private static FactoryConfiguration factoryConfiguration;
    private SessionFactory sessionFactory;

    // can't new FactoryConfiguration() - Outside from class
    private FactoryConfiguration() {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml"); // 1

        configuration.addAnnotatedClass(Customer.class); // 2

        sessionFactory = configuration.buildSessionFactory(); // 3
    }

    public static FactoryConfiguration getInstance() {
        return factoryConfiguration == null ?
                factoryConfiguration = new FactoryConfiguration() :
                factoryConfiguration;
    }

    public Session getSession() {
        Session session = sessionFactory.openSession();
        return session;
    }

//    public SessionFactory getSessionFactory(){
//        return sessionFactory;
//    }
}
