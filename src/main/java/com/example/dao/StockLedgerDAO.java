package com.example.dao;

import com.example.entity.StockLedger;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class StockLedgerDAO {
    
    public void saveStockLedger(StockLedger stockLedger) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(stockLedger);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public StockLedger getStockLedgerById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(StockLedger.class, id);
        }
    }
    
    public List<StockLedger> getAllStockLedgers() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from StockLedger", StockLedger.class).list();
        }
    }
    
    public void updateStockLedger(StockLedger stockLedger) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(stockLedger);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public void deleteStockLedger(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            StockLedger stockLedger = session.get(StockLedger.class, id);
            if (stockLedger != null) {
                session.delete(stockLedger);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
