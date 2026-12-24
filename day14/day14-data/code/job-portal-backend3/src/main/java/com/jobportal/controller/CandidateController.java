package com.jobportal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.service.CandidateService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/candidates")
@RequiredArgsConstructor

public class CandidateController {
	private final CandidateService candidateService;
	/*
	 * Desc - Get candidate details by its id
	 * URI - /candidates/{userId=candidateId} : thanks to @MapsId
	 * Method - GET
		Request data - using path variable
		Successful Response - candidate resp dto SC 200
		Failed resp - SC 404

	 */
	@GetMapping("/{candidateId}")
	public ResponseEntity<?> getCandidateDetails(@PathVariable Long candidateId)
	{
		System.out.println("in get candidate details "+candidateId);
		try {
			return ResponseEntity.ok(candidateService.getCandidateDetails(candidateId));
		} catch (Exception e) {
			return ResponseEntity.notFound().build();
		}
	}
	
	
	
	
	
	/*
	 * Desc - Candidate Registration
	 * URI - /candidates
	 * Method - POST
		Request data - payload (request body )
		Successful Response - Api Resp DTO + SC 201
		Failed resp - SC 400

	 */
	
	

}
