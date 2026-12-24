package com.jobportal.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.ResourceNotFoundException;
import com.jobportal.dtos.CandidateResp;
import com.jobportal.entities.Candidate;
import com.jobportal.repository.CandidateRepository;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.json.JsonMapper;

@Service
@Transactional
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {
	private final CandidateRepository candidateRepository;
	//Jackson supplied object mapper
	private final JsonMapper jsonMapper;

	@Override
	public CandidateResp getCandidateDetails(Long candidateId) {
		// invoke repo's method
		Candidate entity=candidateRepository.findById(candidateId)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid candidate ID "));
		//2. entity -> DTO 
		/*
		 * JsonMapper class
		 * Method
		 * public <R> R convertValue(Object src , Class<R> resultClass)
		 * - Loads & creates the Result class instance & populates matching fields
		 * 
		 */
		return jsonMapper.convertValue(entity,CandidateResp.class);
	}

}
