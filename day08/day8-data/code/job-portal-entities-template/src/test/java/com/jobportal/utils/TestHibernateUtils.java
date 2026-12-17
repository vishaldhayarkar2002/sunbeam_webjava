package com.jobportal.utils;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class TestHibernateUtils {
	private static SessionFactory sf;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	sf=HibernateUtils.getSessionFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	sf.close();
	}

	@Test
	void testSessionFactoryCreation() {
		assertNotNull(sf);
	}

}
