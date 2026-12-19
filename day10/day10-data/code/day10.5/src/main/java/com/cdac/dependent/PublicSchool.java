package com.cdac.dependent;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

/*
 * singleton & eager
 * autowire - byName
 * 
 */
public class PublicSchool implements School {
	
	private Teacher subjectTeacher;
	private Coach sportsCoach;

	
	public  PublicSchool() {
		System.out.println("In constructor - " + getClass());
		
	}

	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -" + subjectTeacher);
		subjectTeacher.teach();
	}
	
	

	@Override
	public void organizeSportsEvent() {
		System.out.println("Preparing for sports event");
		System.out.println(sportsCoach.getDailyWorkout());
		
	}
	
	

	

	// init method
	public void myInit() {
		System.out.println("in init");
	}

	// destory method
	public void myDestroy() {
		System.out.println("in destroy of "+getClass());
	}
	//setter Based D.I

	public void setSubjectTeacher(Teacher subjectTeacher1) {
		System.out.println("in set teacher ");
		this.subjectTeacher = subjectTeacher1;
	}

	public void setSportsCoach(Coach sportsCoach1) {
		System.out.println("in set coach ");
		this.sportsCoach = sportsCoach1;
	}
	
	
	

}
