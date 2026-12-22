package com.jobportal.controller;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/test") // to add base url-pattern
public class TestController {
	public TestController() {
		System.out.println("in ctor " + getClass());
	}
	/*
	 * URI - /test/test1
	 * Method - GET
	 * Result - TimeStamp (model atttibute  : ModelAndView)
	 */
	@GetMapping("/test1")
	public ModelAndView testModelAndView() {
		System.out.println("in test m n v");
		return new ModelAndView("display/display1","server_ts", LocalDateTime.now());
	}
	/*
	 * URI - /test/test2
	 * Method - GET
	 * Result - Time , List<Integer> (model atttibutes  : Model)
	 */
	@GetMapping("/test2")
	public String testModelMap(Model modelMap)
	{
		System.out.println("in test model "+modelMap);//{}
		//add 2 attributes
		modelMap.addAttribute("server_time", LocalTime.now())
		.addAttribute("number_list", List.of(10, 20, 30, 40));
		System.out.println("after - model map again "+modelMap);
		return "display/display2"; //-> D.S (LVN ) -> V.R -> /WEB-INF/views/display/display2.jsp -> D.S adds these model attributes : request scope -> forward -> JSP
		
	}
	
	
	
	
	
	
	
}
