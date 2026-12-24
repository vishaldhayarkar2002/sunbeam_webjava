package com.jobportal.service;

import java.util.List;

import com.jobportal.dtos.JobDTO;

public interface JobApplicationService {

	List<JobDTO> getAvailableJobsByCandidate(Long candidateId);
//apply for job
	
}
