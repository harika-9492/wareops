package com.example.dao;

import com.example.entity.PurchaseReceipt;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class PurchaseReceiptDAO {
    
    public void savePurchaseReceipt(PurchaseReceipt purchaseReceipt) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(purchaseReceipt);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public PurchaseReceipt getPurchaseReceiptById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(PurchaseReceipt.class, id);
        }
    }
    
    public List<PurchaseReceipt> getAllPurchaseReceipts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from PurchaseReceipt", PurchaseReceipt.class).list();
        }
    }
    
    public void updatePurchaseReceipt(PurchaseReceipt purchaseReceipt) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(purchaseReceipt);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public void deletePurchaseReceipt(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            PurchaseReceipt purchaseReceipt = session.get(PurchaseReceipt.class, id);
            if (purchaseReceipt != null) {
                session.delete(purchaseReceipt);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}