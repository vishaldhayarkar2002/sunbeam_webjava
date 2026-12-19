package com.cdac.tester;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cdac.dependent.PublicSchool;

public class TestSpringContainer {

	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("bean-config.xml")) {
			System.out.println("SC up and Running !!!!");
			// get public school from SC
			PublicSchool school1 = ctx.getBean("public_school", PublicSchool.class);
			school1.manageAcademics();
			school1.organizeSportsEvent();
			school1.identifyFunds();
		} // JVM : ctx.close() -> calls destroy method only on singleton

		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
