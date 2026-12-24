package com.jobportal.service;

import org.jspecify.annotations.Nullable;

import com.jobportal.dtos.CandidateResp;

public interface CandidateService {

	CandidateResp getCandidateDetails(Long candidateId);
//get candidate details by its id (for the candidate dashboard)
	//register candidate
}
