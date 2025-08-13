package org.example;

import jakarta.persistence.NoResultException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.example.HibernateUtil;

import java.util.List;

public class ApplicantDAO {

    // ✅ Check if username already exists
    public static boolean usernameExists(String username) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "select count(a) from Applicant a where a.username = :username", Long.class
            );
            query.setParameter("username", username);
            return query.uniqueResult() > 0;
        }
    }

    // ✅ Check if full name already exists
    public static boolean fullNameExists(String fullName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "select count(a) from Applicant a where a.full_name = :fullName", Long.class
            );
            query.setParameter("fullName", fullName);
            return query.uniqueResult() > 0;
        }
    }

    // ✅ Save a new applicant
    public static boolean save(Applicant applicant) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(applicant);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    // ✅ Update applicant info
    public static void updateApplicant(Applicant applicant) {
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

    // ✅ Get applicant by ID
    public static Applicant getApplicantById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Applicant.class, id);
        }
    }

    // ✅ Get all applicants
    public static List<Applicant> getAllApplicants() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Applicant", Applicant.class).list();
        }
    }

    // ✅ Delete applicant
    public static void deleteApplicant(Applicant applicant) {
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

    // ✅ Check if either username or full name exists
    public static boolean isDuplicate(String username, String fullName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "select count(a) from Applicant a where a.username = :username or a.full_name = :fullName", Long.class
            );
            query.setParameter("username", username);
            query.setParameter("fullName", fullName);
            return query.uniqueResult() > 0;
        }
    }

    // ✅ Get applicant by username
    public static Applicant getApplicantByUsername(String username) {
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

    // 🔧 Add filters/search methods as needed
}
