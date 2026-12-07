package com.maxim.tracker.dao;

import com.maxim.tracker.dto.FilterDto;
import com.maxim.tracker.entity.Application;
import org.hibernate.Filter;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ApplicationDaoImpl implements ApplicationDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Application> getAllApplications(FilterDto filter) {
        Session session = sessionFactory.getCurrentSession();
//        начало формирования запроса для универсальных фильтров
        StringBuilder hql = new StringBuilder(  "FROM Application a WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        if(filter.status() != null) {
            hql.append("AND a.status.name = :status");
            params.put("status", filter.status());
        }
        if(filter.position() != null) {
            hql.append("AND a.position = :position");
            params.put("position", filter.position());
        }

        Query<Application> query =
                session.createQuery(hql.toString(), Application.class);

        params.forEach(query::setParameter);




        return query.getResultList();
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

    @Override
    public void deleteApplication(Application app) {
        Session session = sessionFactory.getCurrentSession();
        session.remove(app);
    }
}
