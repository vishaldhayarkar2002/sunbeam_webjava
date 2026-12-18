package com.jobportal.dao;

import com.jobportal.entities.Company;

public interface CompanyDao {
	Company getCompanyDetailsById(Long companyId);

	Company getCompanyDetailsByIdWithJoinFetch(Long companyId);
}
