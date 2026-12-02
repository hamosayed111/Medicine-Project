
package com.university.medicine;

import com.university.medicine.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class Medicine {

    public static void main(String[] args) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            // Insert a temporary manufacturer into Neon
            session.createNativeMutationQuery(
                "INSERT INTO manufacturer (name, country) " +
                "VALUES ('JAVA_NEON_CONNECTION_TEST', 'Test Country')"
            ).executeUpdate();

            transaction.commit();

            System.out.println("SUCCESS: Java connected to Neon!");
            System.out.println("Temporary record inserted successfully.");

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            System.out.println("FAILED: Could not insert into Neon.");
            e.printStackTrace();

        } finally {
            HibernateUtil.shutdown();
        }
    }
}
