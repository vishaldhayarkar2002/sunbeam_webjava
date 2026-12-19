package com.cdac.dependent;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

/*
 * singleton & eager
 * 
 * 
 */
@Component("public_school")
public class PublicSchool implements School {
	
	@Autowired
	private Teacher[] subjectTeachers;
	@Autowired
	private Coach[] sportsCoaches;

	
	

	public PublicSchool() {
		System.out.println("in ctor of "+getClass());
		
	}



	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -" + subjectTeachers);
		Arrays.stream(subjectTeachers) //Stream<Teacher>
		.forEach(t -> t.teach());
	}
	
	

	@Override
	public void organizeSportsEvent() {
		System.out.println("Preparing for sports event");
		Arrays.stream(sportsCoaches)
		.forEach(c -> System.out.println(c.getDailyWorkout()));
		
	}
	
	

	

	// init method
	@PostConstruct
	public void myInit() {
		System.out.println("in init");
	}

	// destory method
	@PreDestroy
	public void myDestroy() {
		System.out.println("in destroy of "+getClass());
	}
	
	
	
	

}
