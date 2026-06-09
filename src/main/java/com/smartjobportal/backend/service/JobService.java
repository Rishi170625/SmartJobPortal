package com.smartjobportal.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartjobportal.backend.entity.Job;
import com.smartjobportal.backend.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }
    
    public List<Job> searchJobs(String title) {
        return jobRepository.findByTitleContaining(title);
    }

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
public Job updateJob(Long id, Job updatedJob) {

    Job existingJob = jobRepository.findById(id).orElse(null);

    if (existingJob != null) {

        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setDescription(updatedJob.getDescription());

        return jobRepository.save(existingJob);
    }

    return null;
}
}