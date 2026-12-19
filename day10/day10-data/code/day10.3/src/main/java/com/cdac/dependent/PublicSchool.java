package com.cdac.dependent;

import com.cdac.dependency.Coach;
import com.cdac.dependency.Teacher;

/*
 * singleton & eager
 * mandatory - funds , teacher , coach
 * 
 */
public class PublicSchool implements School {
	private long funds;
	private Teacher subjectTeacher;
	private Coach sportsCoach;

	
	private PublicSchool(long myFunds, Teacher myTeacher,Coach coach) {
		System.out.println("In constructor - " + getClass());
		this.subjectTeacher = myTeacher;
		this.funds = myFunds;
		this.sportsCoach=coach;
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
	//factory method based D.I (least recommended!)
	public static PublicSchool myFactoryMethod(long funds1,Teacher teacher1,Coach coach1)
	{
		System.out.println("in factory method");
		return new PublicSchool(funds1, teacher1,coach1);
		
	}
	

}
