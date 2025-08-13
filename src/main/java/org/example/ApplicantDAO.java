package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import org.example.Applicant;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class ApplicantDAO {

    public void saveApplicant(Applicant applicant) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(applicant);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void updateApplicant(Applicant applicant) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(applicant);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Applicant getApplicantById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Applicant.class, id);
        }
    }

    public List<Applicant> getAllApplicants() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Applicant", Applicant.class).list();
        }
    }

    public void deleteApplicant(Applicant applicant) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(applicant);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    public boolean isDuplicate(String username, String fullName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "select count(a) from Applicant a where a.username = :username or a.full_name = :fullName", Long.class
            );
            query.setParameter("username", username);
            query.setParameter("fullName", fullName);
            return query.uniqueResult() > 0;
        }
    }
    public Applicant getApplicantByUsername(String username) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Applicant> query = session.createQuery(
                    "from Applicant a where a.username = :username", Applicant.class
            );
            query.setParameter("username", username);
            return query.uniqueResult(); // returns null if not found
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Additional search/filter methods
}
