package com.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entities.Job;


public interface JobRepository extends JpaRepository<Job,Long> {
	

}
