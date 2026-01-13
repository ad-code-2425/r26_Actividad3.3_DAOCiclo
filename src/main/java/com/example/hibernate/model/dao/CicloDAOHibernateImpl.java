package com.example.hibernate.model.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.example.hibernate.model.Ciclo;


public class CicloDAOHibernateImpl implements ICicloDAO {

    private final SessionFactory sessionFactory;

    public CicloDAOHibernateImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void save(Ciclo ciclo) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(ciclo); // Se puede usar save() también
            tx.commit();
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void update(Ciclo ciclo) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.merge(ciclo); // merge para actualizar la entidad
            tx.commit();
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Ciclo ciclo) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.remove(ciclo);
            tx.commit();
        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public Ciclo findById(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Ciclo.class, id);
        }
    }

    @Override
    public List<Ciclo> findAll() {
        try (Session session = sessionFactory.openSession()) {
            Query<Ciclo> query = session.createQuery("from Ciclo", Ciclo.class);
            return query.list();
        }
    }
}
