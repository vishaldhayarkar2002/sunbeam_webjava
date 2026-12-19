package com.cdac.dependent;

import com.cdac.dependency.EnglishTeacher;
import com.cdac.dependency.MathsTeacher;
import com.cdac.dependency.Teacher;

public class PublicSchool implements School {	
	private Teacher subjectTeacher;//=new EnglishTeacher();
	
	//constructor Based D.I
	public PublicSchool(Teacher myTeacher) {
		System.out.println("In constructor - " + getClass());	
		this.subjectTeacher=myTeacher;
	}

	@Override
	public void manageAcademics() {
		System.out.println("Managing academics here -"+subjectTeacher);
		subjectTeacher.teach();
	}	
	//init method
	public void myInit() {
		System.out.println("in init");
	}
	
	//destory method
		public void myDestroy() {
			System.out.println("in destroy");
		}

}
