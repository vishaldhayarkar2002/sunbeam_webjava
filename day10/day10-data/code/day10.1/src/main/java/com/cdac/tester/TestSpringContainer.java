package com.cdac.tester;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cdac.dependent.PublicSchool;

public class TestSpringContainer {

	public static void main(String[] args) {
		try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("bean-config.xml")) {
			System.out.println("SC up and Running !!!!");
			// get public school from SC
			PublicSchool school1 = ctx.getBean("public_school", PublicSchool.class);
			PublicSchool school2 = ctx.getBean("public_school", PublicSchool.class);
			System.out.println(school1 == school2);// t : singleton, f : prototype
			school1.manageAcademics();
			school2.manageAcademics();
		} // JVM : ctx.close() -> calls destroy method only on singleton

		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
