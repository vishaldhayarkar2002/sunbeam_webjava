package com.jobportal.dtos;

import java.time.LocalDate;

public record CandidateResp(String phone, Integer totalExperienceInYears, String highestQualification,

		LocalDate dob,

		String address,

		String linkedinUrl) {

}
