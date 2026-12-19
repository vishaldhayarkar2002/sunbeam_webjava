package com.cdac.dependent;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

/*
 * singleton & eager
 * mandatory - funds , teacher
 * optional - Coach
 */
public class PublicSchool implements School {
	private long funds;
	private Teacher subjectTeacher;
	private Coach sportsCoach;

	// constructor Based D.I
	public PublicSchool(long myFunds, Teacher myTeacher) {
		System.out.println("In constructor - " + getClass());
		this.subjectTeacher = myTeacher;
		this.funds = myFunds;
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
	
	

	@Override
	public void identifyFunds() {
		System.out.println("Public school has funds - "+funds);
		
	}

	// init method
	public void myInit() {
		System.out.println("in init");
	}

	// destory method
	public void myDestroy() {
		System.out.println("in destroy of "+getClass());
	}
	// setter based D.I

	public void setSportsCoach(Coach myCoach) {
		this.sportsCoach = myCoach;
		System.out.println("in setter - coach");
	}
	

}
