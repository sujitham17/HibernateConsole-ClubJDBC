package com.kce.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory1;
    private static final SessionFactory sessionFactory2;

    static {
        try {
            sessionFactory1 = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();

            sessionFactory2 = new Configuration()
                    .configure("hibernate-cfg2.xml")
                    .buildSessionFactory();

        } catch (Throwable ex) {
            System.err.println("SessionFactory creation failed.");
            ex.printStackTrace();
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory1() {
        return sessionFactory1;
    }

    public static SessionFactory getSessionFactory2() {
        return sessionFactory2;
    }
}
