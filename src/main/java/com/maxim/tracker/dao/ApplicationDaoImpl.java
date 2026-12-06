package com.maxim.tracker.dao;

import com.maxim.tracker.entity.Application;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ApplicationDaoImpl implements ApplicationDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Application> getAllApplications() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Application", Application.class).getResultList();
    }

    @Override
    public Application getApplicationById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.find(Application.class, id);
    }

    @Override
    public void deleteApplication(int id) {

    }

    @Override
    public Application saveApplication(Application app) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(app);
        return app;
    }
}
