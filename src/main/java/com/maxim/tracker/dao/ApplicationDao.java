package com.maxim.tracker.dao;

import com.maxim.tracker.entity.Application;

import java.util.List;

public interface ApplicationDao {
    public List<Application> getAllApplications();

    public Application getApplicationById(int id);

    public void deleteApplication(int id);

    public Application saveApplication(Application app);

}
