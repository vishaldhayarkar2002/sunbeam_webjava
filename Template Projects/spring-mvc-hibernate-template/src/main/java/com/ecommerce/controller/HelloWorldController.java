package com.ecommerce.controller;

import java.time.LocalDateTime;
import java.util.logging.Handler;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller // declares a spring bean -  with request handling
public class HelloWorldController {

	public HelloWorldController()
{
		System.out.println("in ctor of "+ getClass());
		
		}
	
//	Request handling method 
//	URI
//	method get 
//	renders home.jsp
	
	@GetMapping("/")
	public String renderHomePage(Model modelMap) {
		System.out.println("in render home page"+ modelMap);
		modelMap.addAttribute("timestamp", LocalDateTime.now());
		return "home";
	}
	
//	Handler returns explclity 
//	forwards(RequestDispatcher rd = request.getRequestdispatcher(AVN); rd.forward(reques, resp);
//	JSP : EL $ {...} render
}
