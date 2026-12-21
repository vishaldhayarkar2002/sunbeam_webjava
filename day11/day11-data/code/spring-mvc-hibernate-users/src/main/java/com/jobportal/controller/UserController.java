package com.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jobportal.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {
	//depcy
	@Autowired
	private UserService userService;
	public UserController() {
		System.out.println("in ctor of "+getClass());
	}
	/*
	 * URI /users/list
	 * Method - GET
	 * Ret - LVN + model attribute Map
	 */
	@GetMapping("/list")
	public String renderUserList(Model map) {
		System.out.println("in render user list "+map);//{}
		//invoke service layer method -> add list -> model map
		map.addAttribute("user_list",userService.getAllUsers());
		return "user/list";
	}

}
