package org.example;

import org.example.Registrar;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.example.HibernateUtil;

import java.util.List;

public class RegistrarDAO {

    public void saveRegistrar(Registrar registrar) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(registrar);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void updateRegistrar(Registrar registrar) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(registrar);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Registrar getRegistrarById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Registrar.class, id);
        }
    }

    public void deleteRegistrar(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Registrar registrar = session.get(Registrar.class, id);
            if (registrar != null) {
                session.delete(registrar);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<Registrar> getAllRegistrars() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Registrar> query = session.createQuery("from Registrar", Registrar.class);
            return query.list();
        }
    }

    public boolean isDuplicate(String username, String fullName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "select count(r) from Registrar r where r.username = :username or r.full_name = :fullName", Long.class
            );
            query.setParameter("username", username);
            query.setParameter("fullName", fullName);
            return query.uniqueResult() > 0;
        }
    }
}
