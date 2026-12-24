package com.jobportal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.dtos.JobDTO;
import com.jobportal.service.JobApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/job-applications")
@RequiredArgsConstructor

public class JobApplicationController {
	private final JobApplicationService applicationService;
	/*
	 *  Desc - get available jobs 
	 * URI - /job-applications/available/{candidateId}
	 * Method - GET
	 * Payload - path variable - candidate ID
	 * Success Resp - List<Job DTO> , SC 200
	 * Empty list - SC 204
	 */
	@GetMapping("/available/{candidateId}")
	public ResponseEntity<?> getAvailableJobs(@PathVariable Long candidateId)
	{
		System.out.println("in get avlable jobs "+candidateId);
		List<JobDTO> list = applicationService.getAvailableJobsByCandidate(candidateId);
		if(list.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(list);
	}
	
	
	
	
	
	
	/*
	 * Desc - Apply for Job (ROLE_CANDIDATE)
	 * URI - /job-applications
	 * Method - POST
	 * Payload - JSON (job id , candidadte id , cover letter)
	 * Success Resp - Api resp DTO (success)
	 * Failed Resp - Api resp DTO (Failed)
	 */
	
	

}
