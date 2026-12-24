package com.jobportal.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.ResourceNotFoundException;
import com.jobportal.dtos.JobDTO;
import com.jobportal.entities.JobStatus;
import com.jobportal.repository.CandidateRepository;
import com.jobportal.repository.JobApplicationRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class JobApplicationServiceImpl implements JobApplicationService { 
	private final JobApplicationRepository jobApplicationRepository;
	private final CandidateRepository candidateRepository;

	@Override
	public List<JobDTO> getAvailableJobsByCandidate(Long candidateId) {
		if(candidateRepository.existsById(candidateId)) {
		// TODO Auto-generated method stub
		return jobApplicationRepository.getAvailableJobs(JobStatus.AVAILABLE,
				candidateId);
		}
		throw new ResourceNotFoundException("Invalid Candidate ID !!!!");
	}

}
