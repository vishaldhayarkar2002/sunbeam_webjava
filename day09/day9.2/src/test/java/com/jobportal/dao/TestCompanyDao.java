package com.jobportal.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.jobportal.entities.Candidate;
import com.jobportal.entities.Company;
import com.jobportal.entities.LoginDetails;
import com.jobportal.entities.Role;
import com.jobportal.utils.HibernateUtils;

class TestCompanyDao {
	private CompanyDao dao;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		HibernateUtils.getSessionFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		HibernateUtils.getSessionFactory().close();
	}

	@BeforeEach
	void setUp() throws Exception {
		dao=new CompanyDaoImpl();
	}

	@AfterEach
	void tearDown() throws Exception {
		dao = null;
	}
	@Test
	void testSF() {
		assertNotNull(dao);
	}

	@Test
	public void testGetCompanyDetails() {

		Company company = dao.getCompanyDetailsById(6l);
		//company - DETACHED
		System.out.println(company);//success
		company.getJobs().forEach(System.out::println);
		assertEquals("Infosys", company.getCompanyName());
	}
	@Test
	public void testGetCompanyDetailsWithJoinFetch() {

		Company company = dao.getCompanyDetailsByIdWithJoinFetch(6l);
		//company - DETACHED
		System.out.println(company);//success
		company.getJobs().forEach(System.out::println);
		assertEquals("Infosys", company.getCompanyName());
	}

}
