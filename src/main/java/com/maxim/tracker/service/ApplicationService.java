package com.maxim.tracker.service;

import com.maxim.tracker.dto.ApplicationCreateDto;
import com.maxim.tracker.dto.ApplicationResponse;
import com.maxim.tracker.dto.FilterDto;
import com.maxim.tracker.entity.Application;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ApplicationService {
    public List<ApplicationResponse> getAllApplications(FilterDto filter);
    public ApplicationResponse getApplicationById(int id);
    public void deleteApplication(int id);
    public ApplicationResponse createApplication(ApplicationCreateDto app);
    public ApplicationResponse updateApplication(ApplicationCreateDto app, int id);


}
