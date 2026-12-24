package com.jobportal.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.dtos.ApiResponse;
import com.jobportal.dtos.AuthRequest;
import com.jobportal.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
	// dependency
	private final UserService userService;

	/*
	 * Desc - User login 
	 * URL - http://host:port/users/signin 
	 * Method - POST 
	 * Eg .
	 * Candidate | Company | Admin Logs in 
	 * Payload - email , password (Auth Request DTO) 
	 * Success Resp -SC 200 Auth Resp DTO (user id ,name, email , role ,
	 * message) 
	 * Failure Resp - SC 401 ApiResp DTO(status : failure , timestamp ,
	 * message)
	 */
	@PostMapping("/signin")
	public ResponseEntity<?> userSignIn(@RequestBody AuthRequest request)
	{
		System.out.println("in sign in "+request);
		try {
			return ResponseEntity.ok(
					userService.authenticate(request));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED) //SC 401
					.body(new ApiResponse("Failed",LocalDateTime.now(),e.getMessage()));
		}
	}
	

}
