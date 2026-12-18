package com.jobportal.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.jobportal.entities.Candidate;
import com.jobportal.entities.LoginDetails;
import com.jobportal.entities.Role;
import com.jobportal.utils.HibernateUtils;

class TestCandidateDao {
	private CandidateDao dao;
	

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
		dao=new CandidateDaoImpl();
	}

	@AfterEach
	void tearDown() throws Exception {
		dao=null;
	}
	@Test
	void testSF() {
		assertNotNull(dao);
	}
	
//	@Test
//	public void testCandidateSignUp() {
//		LoginDetails details=new LoginDetails("Rama", "Patil", "rama@gmail.com", "rama#123", Role.ROLE_CANDIDATE);
//		Candidate c=new Candidate("9812345678", 3, "B.E", LocalDate.parse("1999-10-20"),"Pune", "http://linkedin.com/rama");
//		//establish Candidate -> LogiDetails
//		c.setMyDetails(details);
//		String mesg = dao.signUp(c);
//		assertEquals(1l, c.getId());
//	}

	

}
