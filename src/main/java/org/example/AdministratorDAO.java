package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class AdministratorDAO {

    public void saveAdministrator(Administrator admin) {
        Transaction transaction = null;
        try (Session session = org.example.HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(admin);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void updateAdministrator(Administrator admin) {
        Transaction transaction = null;
        try (Session session = org.example.HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(admin);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Administrator getAdministratorById(int id) {
        try (Session session = org.example.HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Administrator.class, id);
        }
    }

    public void deleteAdministrator(int id) {
        Transaction transaction = null;
        try (Session session = org.example.HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Administrator admin = session.get(Administrator.class, id);
            if (admin != null) {
                session.delete(admin);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<Administrator> getAllAdministrators() {
        try (Session session = org.example.HibernateUtil.getSessionFactory().openSession()) {
            Query<Administrator> query = session.createQuery("from Administrator", Administrator.class);
            return query.list();
        }
    }
}
