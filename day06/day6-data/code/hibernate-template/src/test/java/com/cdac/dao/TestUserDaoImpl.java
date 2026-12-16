package com.cdac.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.cdac.entities.User;
import com.cdac.utils.HibernateUtils;

class TestUserDaoImpl {
	private UserDao userDao;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		HibernateUtils.getFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		HibernateUtils.getFactory().close();
	}

	@BeforeEach
	void setUp() throws Exception {
		userDao=new UserDaoImpl();
	}

	@AfterEach
	void tearDown() throws Exception {
		userDao=null;
	}

	@Test
	void testCandidateRegistration() {
		//test candidate registration
		//1. create Candidate instance (TRANSIENT)
		User newCandidate=new User("Rama Patil", "rama1@gmail.com", "rama#1234", LocalDate.of(1999, 10, 20), "9224345656",500);
		String message = userDao.signUpCandidate(newCandidate);
		assertEquals(true,message.contains("Candidate registered"));
	}
	@Test
	void testFindByPK() {
		
		User user = userDao.findByPrimaryKey(100l);
		System.out.println(user);
		assertNotNull(user);
	}

}
