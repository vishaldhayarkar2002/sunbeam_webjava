package com.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jobportal.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
	//depcy
	
	private final UserService userService;
	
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
	/*
	 * After clicking on Delete
		URI -  /users/delete/5
		Method - GET
		Data Binding - bing incoming URI var -> method argument
		@PathVariable 
	 */
	@GetMapping("/delete/{userId}")
	public String deleteUserDetails(@PathVariable Long userId,Model map)
	{
		System.out.println("in delete "+userId);
		map.addAttribute("msg",userService.softDeleteUserDetailsById(userId));
		return "user/list";
	}
	

}
