package com.example.dao;

import com.example.entity.Dispatch;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class DispatchDAO {
    
    public void saveDispatch(Dispatch dispatch) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(dispatch);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public Dispatch getDispatchById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Dispatch.class, id);
        }
    }
    
    public List<Dispatch> getAllDispatches() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Dispatch", Dispatch.class).list();
        }
    }
    
    public void updateDispatch(Dispatch dispatch) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(dispatch);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public void deleteDispatch(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Dispatch dispatch = session.get(Dispatch.class, id);
            if (dispatch != null) {
                session.delete(dispatch);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    // Get dispatches by status
    public List<Dispatch> getDispatchesByStatus(String status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Dispatch where status = :status", Dispatch.class)
                .setParameter("status", status)
                .list();
        }
    }
}
