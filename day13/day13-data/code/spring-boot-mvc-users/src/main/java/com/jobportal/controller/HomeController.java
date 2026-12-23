package com.jobportal.controller;

import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
	public String renderHomePage(Model map) {
		System.out.println("in render home page");
		map.addAttribute("server_time",LocalTime.now());
		return "index";//LVN -> AVN (ThymeleafViewResolver) -> src/main/resources/templates/index.html
	}
	
	

}
