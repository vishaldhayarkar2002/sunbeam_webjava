package com.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jobportal.entities.LoginDetails;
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
		return "user/list";//AVN - src/main/resources/templates/user/list.html
	}
	/*
	 * After clicking on Delete
		URI -  /users/delete/5
		Method - GET
		Data Binding - bind incoming URI var -> method argument
		@PathVariable 
		- Method arg level annotation
		- Binds incoming URI variable -> method argument
	 */
	@GetMapping("/delete/{userId}")
	public String deleteUserDetails(@PathVariable Long userId,Model map)
	{
		System.out.println("in delete "+userId);
		map.addAttribute("msg",userService.softDeleteUserDetailsById(userId));
		/*
		 * Since view layer has to be updated , after delete operation -> replace forward by redirect
		 * 
		 */
		System.out.println(map);
		return "redirect:/users/list";
	}
	/*
	 * SC -> WC 
	 * response.sendRedirect("/user/list");
	 * -> client
	 * web browser sends redirect request ->
	 * GET /users/list -> D.S -> H.M -> D.S -> re renders users list
	 */
	/*
	 * URI - /users/add
	 * Method - GET
	 * Payload - none
	 * Resp - LVN -> AVN 
	 */
	@GetMapping("/add")
	public String renderUserSignUpForm(Model map)
	{
		System.out.println("in render sign up form "+map);//{}
		//add empty LginDetail in model attribute map (model -> view)
		map.addAttribute("user_details",new LoginDetails());
		return "/user/add";
	}
	/*
	 * URI - /users/add
	 * Method - POST
	 * Payload - form data
	 * Resp - redirect resp 
	 */
	@PostMapping("/add")
	public String processUserSignUpForm(@ModelAttribute("user_details") LoginDetails details)
	{
		System.out.println("in process sign up form "+details);//login details - fullname , em, password
		
		//invoke service layer method
		System.out.println(userService.signUpCandidate(details));
		
		//after adding user details -> redirect client in the next request -> list view
		return "redirect:/users/list";
	}
	

}
