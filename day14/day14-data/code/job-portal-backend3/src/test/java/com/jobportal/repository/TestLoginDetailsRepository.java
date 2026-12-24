package com.jobportal.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import com.jobportal.entities.LoginDetails;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class TestLoginDetailsRepository {
	@Autowired
	private LoginDetailsRepository repo;

	@Test
	void testSignIn() {
		LoginDetails details = repo.findByStatusTrueAndEmailAndPassword("priya.sharma@gmail.com", "priya@123").get();
		System.out.println(details);
		assertEquals(5l,details.getId());
	}

}
