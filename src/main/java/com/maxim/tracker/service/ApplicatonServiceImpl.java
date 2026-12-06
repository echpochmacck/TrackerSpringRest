package com.maxim.tracker.service;

import com.maxim.tracker.dao.ApplicationDao;
import com.maxim.tracker.dto.ApplicationResponse;
import com.maxim.tracker.entity.Application;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicatonServiceImpl implements ApplicationService {
    @Autowired
    private ApplicationDao appDao;

    @Override
    @Transactional
    public List<ApplicationResponse> getAllApplications() {
        return appDao.getAllApplications().stream()
                .map(app -> new ApplicationResponse(
                        app.getId(),
                        app.getCompany(),
                        app.getPosition(),
                        app.getPayment(),
                        app.getStatus().getName(),
                        app.getCreatedAt()
                ))
                .toList()
                ;
    }

    @Override
    @Transactional
    public ApplicationResponse getApplicationById(int id) {
        Application app = appDao.getApplicationById(id);
        return app != null ? new ApplicationResponse(app.getId(),
                app.getCompany(),
                app.getPosition(),
                app.getPayment(),
                app.getStatus().getName(),
                app.getCreatedAt()) : null;
    }

    @Override
    public void deleteApplication(int id) {

    }

    @Override
    public ApplicationResponse createApplication(int id) {
        return null;
    }
}
