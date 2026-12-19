package com.cdac.dependent;

import java.util.Arrays;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

/*
 * singleton & eager
 * autowire - byName
 * 
 */
public class PublicSchool implements School {
	
	private Teacher[] subjectTeachers;
	private Coach[] sportsCoaches;

	
	

	public PublicSchool(Teacher[] subjectTeachers, Coach[] sportsCoaches) {
		System.out.println("in ctor of "+getClass());
		this.subjectTeachers = subjectTeachers;
		this.sportsCoaches = sportsCoaches;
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
	public void myInit() {
		System.out.println("in init");
	}

	// destory method
	public void myDestroy() {
		System.out.println("in destroy of "+getClass());
	}
	
	
	
	

}
