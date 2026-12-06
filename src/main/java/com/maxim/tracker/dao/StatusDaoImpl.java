package com.maxim.tracker.dao;

import com.maxim.tracker.entity.Status;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class StatusDaoImpl implements StatusDao{
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public Status getStatusById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.find(Status.class, id);
    }
}
