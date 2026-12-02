
package com.university.medicine.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory SESSION_FACTORY =
            buildSessionFactory();

    private static SessionFactory buildSessionFactory() {

        try {

            Configuration configuration = new Configuration();

            configuration.configure("hibernate.cfg.xml");

            return configuration.buildSessionFactory();

        } catch (Throwable exception) {

            System.err.println(
                    "Hibernate SessionFactory creation failed!"
            );

            exception.printStackTrace();

            throw new ExceptionInInitializerError(exception);
        }
    }

    public static SessionFactory getSessionFactory() {

        return SESSION_FACTORY;
    }

    public static void shutdown() {

        if (SESSION_FACTORY != null &&
                !SESSION_FACTORY.isClosed()) {

            SESSION_FACTORY.close();
        }
    }
}
