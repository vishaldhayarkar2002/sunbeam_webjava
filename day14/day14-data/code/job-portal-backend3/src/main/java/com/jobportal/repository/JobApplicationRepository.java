package com.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jobportal.dtos.JobDTO;
import com.jobportal.entities.JobApplication;
import com.jobportal.entities.JobStatus;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

	//get available jobs for the candidate
	@Query("""
			  select new com.jobportal.dtos.JobDTO
			  (j.jobType,j.salary,j.requiredExperienceInYears,
			c.companyName) from Job j join j.myCompany c 
			  where j.status=:sts and j.id not in 
			  (select ja.appliedJob.id from JobApplication ja where ja.applicant.id=:cid)
			""")
			List<JobDTO> getAvailableJobs(@Param("sts") JobStatus status,@Param("cid")Long candidateId);
	
	

}
