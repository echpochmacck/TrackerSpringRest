package com.maxim.tracker.service;

import com.maxim.tracker.dao.ApplicationDao;
import com.maxim.tracker.dao.StatusDao;
import com.maxim.tracker.dto.ApplicationCreateDto;
import com.maxim.tracker.dto.ApplicationResponse;
import com.maxim.tracker.dto.FilterDto;
import com.maxim.tracker.entity.Application;
import com.maxim.tracker.entity.Status;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {
    @Autowired
    private ApplicationDao appDao;

    @Autowired
    private StatusDao statusDao;

    @Override
    @Transactional
    public List<ApplicationResponse> getAllApplications(FilterDto filter) {
        return appDao.getAllApplications(filter).stream()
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
    @Transactional
    public void deleteApplication(int id) {
        Application app = appDao.getApplicationById(id);
        appDao.deleteApplication(app);
    }

    @Override
    @Transactional
    public ApplicationResponse createApplication(ApplicationCreateDto dto) {
        Application app = new Application();
        app.setCompany(dto.company());
        app.setPosition(dto.position());
        app.setPayment(dto.payment());
        Status status = statusDao.getStatusById(dto.statusId());
        app.setStatus(status);

        Application res = appDao.saveApplication(app);
        return new ApplicationResponse(
                res.getId(),
                res.getCompany(),
                res.getPosition(),
                res.getPayment(),
                res.getStatus().getName(),
                res.getCreatedAt());
    }

    @Override
    @Transactional
    public ApplicationResponse updateApplication(ApplicationCreateDto dto, int id) {
        Application app = appDao.getApplicationById(id);
        app.setCompany(dto.company());
        app.setPosition(dto.position());
        app.setPayment(dto.payment());

        Status status = statusDao.getStatusById(dto.statusId());
        app.setStatus(status);

        Application res = appDao.saveApplication(app);
        return new ApplicationResponse(
                res.getId(),
                res.getCompany(),
                res.getPosition(),
                res.getPayment(),
                res.getStatus().getName(),
                res.getCreatedAt());
    }
}
