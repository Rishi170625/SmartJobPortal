package com.smartjobportal.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.smartjobportal.backend.entity.Application;
import com.smartjobportal.backend.service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin("*")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping
    public Application applyJob(@RequestBody Application application) {

        return applicationService.applyJob(application);

    }

    @GetMapping
    public List<Application> getAllApplications() {

        return applicationService.getAllApplications();

    }

}