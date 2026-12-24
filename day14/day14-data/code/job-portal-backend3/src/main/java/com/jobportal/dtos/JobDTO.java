package com.jobportal.dtos;

import com.jobportal.entities.JobType;

/*
 * job type , salary	, required experience in years , company name
 */
public record JobDTO(JobType jobType ,
		Integer salary,
		Integer requiredExperienceInYears,
		String companyName) {

}
