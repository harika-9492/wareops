package com.example.dao;

import com.example.entity.ReturnLog;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class ReturnLogDAO {
    
    public void saveReturnLog(ReturnLog returnLog) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(returnLog);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public ReturnLog getReturnLogById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(ReturnLog.class, id);
        }
    }
    
    public List<ReturnLog> getAllReturnLogs() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from ReturnLog", ReturnLog.class).list();
        }
    }
    
    public void updateReturnLog(ReturnLog returnLog) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(returnLog);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public void deleteReturnLog(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            ReturnLog returnLog = session.get(ReturnLog.class, id);
            if (returnLog != null) {
                session.delete(returnLog);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    // Get returns by status
    public List<ReturnLog> getReturnsByStatus(String status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from ReturnLog where status = :status", ReturnLog.class)
                .setParameter("status", status)
                .list();
        }
    }
}