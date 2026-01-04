package com.example.dao;

import com.example.entity.PurchaseItem;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class PurchaseItemDAO {
    
    public void savePurchaseItem(PurchaseItem purchaseItem) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(purchaseItem);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public PurchaseItem getPurchaseItemById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(PurchaseItem.class, id);
        }
    }
    
    public List<PurchaseItem> getAllPurchaseItems() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from PurchaseItem", PurchaseItem.class).list();
        }
    }
    
    public void updatePurchaseItem(PurchaseItem purchaseItem) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(purchaseItem);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    public void deletePurchaseItem(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            PurchaseItem purchaseItem = session.get(PurchaseItem.class, id);
            if (purchaseItem != null) {
                session.delete(purchaseItem);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
    
    // Get items by receipt
    public List<PurchaseItem> getItemsByReceipt(int receiptId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from PurchaseItem where receiptid = :receiptId", PurchaseItem.class)
                .setParameter("receiptId", receiptId)
                .list();
        }
    }
}