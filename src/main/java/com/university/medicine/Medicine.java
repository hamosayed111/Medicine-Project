package com.university.medicine;

import com.university.medicine.util.HibernateUtil;

import org.hibernate.Session;

import java.sql.Connection;

public class Medicine {

    public static void main(String[] args) {

        try {

            Session session = HibernateUtil
                    .getSessionFactory()
                    .openSession();

            try {

                session.doWork((Connection connection) -> {

                    System.out.println(
                            "================================"
                    );

                    System.out.println(
                            "DATABASE CONNECTION SUCCESSFUL!"
                    );

                    System.out.println(
                            "================================"
                    );

                    System.out.println(
                            "Database: "
                            + connection.getCatalog()
                    );

                    System.out.println(
                            "Username: "
                            + connection.getMetaData().getUserName()
                    );

                    System.out.println(
                            "PostgreSQL Version: "
                            + connection.getMetaData()
                                    .getDatabaseProductVersion()
                    );
                });

            } finally {

                session.close();
            }

        } catch (Exception exception) {

            System.err.println(
                    "DATABASE CONNECTION FAILED!"
            );

            exception.printStackTrace();

        } finally {

            HibernateUtil.shutdown();
        }
    }
}