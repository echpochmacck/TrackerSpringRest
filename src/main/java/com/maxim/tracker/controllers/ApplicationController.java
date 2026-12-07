package com.maxim.tracker.controllers;

import com.maxim.tracker.Exceptions.AppIncorrectData;
import com.maxim.tracker.Exceptions.ApplicationException;
import com.maxim.tracker.dto.ApplicationCreateDto;
import com.maxim.tracker.dto.ApplicationResponse;
import com.maxim.tracker.dto.FilterDto;
import com.maxim.tracker.entity.Application;
import com.maxim.tracker.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApplicationController {
    @Autowired
    private ApplicationService appService;

    @GetMapping("/apps")
    public List<ApplicationResponse> getAllApplications(@ModelAttribute FilterDto filter) {
        return appService.getAllApplications(filter);
    }

    @GetMapping("/apps/{id}")
    public ApplicationResponse getApplication(@PathVariable("id") int id) {
        ApplicationResponse applicationResponse = appService.getApplicationById(id);
        if (applicationResponse == null) {
            throw new ApplicationException("there is no application with id = " + id);
        } else {
            return applicationResponse;
        }
    }

    @PostMapping("/apps")
    public ApplicationResponse getApplication(@RequestBody ApplicationCreateDto app) {
        return appService.createApplication(app);
    }

    @PatchMapping("/apps/{id}")
    public ApplicationResponse getApplication(@RequestBody ApplicationCreateDto app,
                                              @PathVariable("id") int id) {
        return appService.updateApplication(app, id);
    }
    @DeleteMapping("/apps/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplication(@PathVariable("id") int id) {
         appService.deleteApplication(id);
    }

    @ExceptionHandler

    public ResponseEntity<AppIncorrectData> handleException(ApplicationException exception) {
        AppIncorrectData appIncorrectData = new AppIncorrectData();
        appIncorrectData.setDetail(exception.getMessage());
        return new ResponseEntity<AppIncorrectData>(appIncorrectData, HttpStatus.NOT_FOUND);
    }
}
