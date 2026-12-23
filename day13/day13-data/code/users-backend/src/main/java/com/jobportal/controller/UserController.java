package com.jobportal.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.entities.LoginDetails;
import com.jobportal.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController //mandatory annotation to declare a spring bean - req handling logic & returns data -> json (=@Controller + @ResponseBody : method)
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
	//Dependency 
	private final UserService userService;
	
	/* Desc - Get all available users
	 * URI - /users
	 * Method - GET
	 * Payload - none
	 * Successful Response - SC 200 , List<User> -> Json[] : @RepsonseBody
	 * In case of no users - SC 204 (NO_CONTENT) 
	 */
	@GetMapping
	public ResponseEntity<?> getAllAvailableUsers() {
		System.out.println("in list users");
		List<LoginDetails> list = userService.getAllUsers();
		if(list.isEmpty())
		{
			//SC 204
			return ResponseEntity.noContent().build();
		}
		//non empty SC 200 , List
		return ResponseEntity.ok(list);
	}
	/* Desc - Add new user
	 * URI - /users
	 * Method - POST
	 * Payload - request body (full name ,email , pwd)
	 * Successful Response - SC 201 , String  : @RepsonseBody
	 * Error Resp - SC 400 | 409 , String (reg failed)
	 * ResponseEntity class
	 * ResponseEntity.status(HttpStatusCode code,T body);
	 * - Builds response entity with specified status code & body content
	 */
	@PostMapping
	public ResponseEntity<?> registerCandidate(@RequestBody LoginDetails details) 
	{
		System.out.println("in add candidate "+details);
		try {
		return ResponseEntity.status(HttpStatus.CREATED) //SC 201
				.body(userService.signUpCandidate(details));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body(e.getMessage());
		}
	}

}
