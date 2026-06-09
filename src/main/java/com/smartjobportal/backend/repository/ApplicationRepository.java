package com.smartjobportal.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartjobportal.backend.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

}