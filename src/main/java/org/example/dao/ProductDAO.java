package org.example.dao;

import org.example.entity.Product;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

/*

        DAO : data access object

        DTO : data transfer object

 */


public class ProductDAO {

    // CREATE (PUT into DB + cache)
    public void save(Product product) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            session.save(product); // goes to DB + cache

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    // READ (GET from cache)
    public Product get(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Product.class, id); // cache first, DB if not in cache
        }
    }

    // UPDATE (PUT updated value into cache)
    public void update(Long id, String newName) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product p = session.get(Product.class, id);
            p.setName(newName);

            session.update(p); // updates DB + cache

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    // DELETE (REMOVE from cache)
    public void delete(Long id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Product p = session.get(Product.class, id);
            session.delete(p); // removes from DB + cache

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }
}
