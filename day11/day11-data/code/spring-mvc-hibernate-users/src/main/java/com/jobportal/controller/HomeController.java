package com.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller //declares a spring bean having req handling logic
//singleton & eager 
public class HomeController {
	public HomeController() {
		System.out.println("in ctor of "+getClass());
	}
	/*
	 * Render index page
	 * - return LVN : index
	 * URL - http://host:port/spring-mvc/
	 * Method - GET
	 */
	@GetMapping("/")
	public String renderHomePage() {
		System.out.println("in render home page");
		return "index";//LVN -> AVN (ViewResolver) -> /WEB-INF/views/index.jsp
	}
	
	

}
