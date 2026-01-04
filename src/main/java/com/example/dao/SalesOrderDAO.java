package com.example.dao;

import com.example.entity.SalesOrder;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class SalesOrderDAO {
    
    public void saveSalesOrder(SalesOrder salesOrder) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(salesOrder);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public SalesOrder getSalesOrderById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(SalesOrder.class, id);
        }
    }
    
    public List<SalesOrder> getAllSalesOrders() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from SalesOrder", SalesOrder.class).list();
        }
    }
    
    public void updateSalesOrder(SalesOrder salesOrder) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(salesOrder);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public void deleteSalesOrder(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            SalesOrder salesOrder = session.get(SalesOrder.class, id);
            if (salesOrder != null) {
                session.delete(salesOrder);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    // Get orders by status
    public List<SalesOrder> getOrdersByStatus(String status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from SalesOrder where status = :status", SalesOrder.class)
                .setParameter("status", status)
                .list();
        }
    }
    
}