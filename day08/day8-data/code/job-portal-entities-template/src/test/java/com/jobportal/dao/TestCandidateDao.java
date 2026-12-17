package com.jobportal.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import com.jobportal.utils.HibernateUtils;

class TestCandidateDao {
	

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
		
	}

	@AfterEach
	void tearDown() throws Exception {
		
	}

	

}
