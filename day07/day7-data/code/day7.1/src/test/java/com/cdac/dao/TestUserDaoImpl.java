package com.cdac.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.cdac.dtos.UserDetails;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;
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
	@Test
	void testGetAllUsers() {
		
		List<User> users = userDao.getAllUsers();
		users.forEach(System.out::println);
		assertEquals(2, users.size());
	}
	
	@Test
	void testUserSignIn() {
		
		User user = userDao.signIn("aarav.admin@jobportal.in", "12345");
		System.out.println(user);
		assertEquals("Aarav Sharma",user.getFullName());
	}
	@Test
	void testGetLastNamesByRole() {
		
		List<String> list = userDao.findFullNamesByRole(UserRole.ROLE_CANDIDATE);
		list.forEach(System.out::println);
		assertEquals(4, list.size());
	}
	@Test
	void testProjectionWithDTO() {
		
		  List<UserDetails> details = userDao.findSelectedDetails(UserRole.ROLE_COMPANY);
		details.forEach(System.out::println);
		assertEquals(3,details.size());
	}
	
	@Test
	void testBulkUpdate() {
		
		String message = userDao.applyBulkDiscount(UserRole.ROLE_CANDIDATE, LocalDate.parse("2000-01-01"),100);
		assertEquals(true, message.contains("3"));
	}
	
	@Test
	void testDeleteUser() {
		
		String message = userDao.deleteByEmail("rama1@gmail.com");
		assertEquals("deleted successfully", message);
	}

}
