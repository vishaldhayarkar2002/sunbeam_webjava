package com.jobportal.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.entities.User;
import com.jobportal.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController // mandatory annotation to declare a spring bean - req handling logic & returns
				// data -> json (=@Controller + @ResponseBody : method)
@RequestMapping("/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
	// Dependency
	private final UserService userService;

	/*
	 * Desc - Get all available users URI - /users Method - GET Payload - none
	 * Successful Response - SC 200 , List<User> -> Json[] : @RepsonseBody In case
	 * of no users - SC 204 (NO_CONTENT)
	 */
	@GetMapping
	public ResponseEntity<?> getAllAvailableUsers() {
		System.out.println("in list users");
		List<User> list = userService.getAllUsers();
		if (list.isEmpty()) {
			// SC 204 => NO_CONTENT
			return ResponseEntity.noContent().build();
		}
		// non empty SC 200 , List
		return ResponseEntity.ok(list);
	}

	/*
	 * Desc - Add new user URI - /users Method - POST Payload - request body (full
	 * name ,email , pwd) Successful Response - SC 201 , String : mesg @RepsonseBody
	 * Error Resp - SC 400 | 409 , String (reg failed) ResponseEntity class
	 * ResponseEntity.status(HttpStatusCode code,T body); - Builds response entity
	 * with specified status code & body content
	 */
	@PostMapping
	public ResponseEntity<?> registerCandidate(@RequestBody User details) {
		System.out.println("in add candidate " + details);
		try {
			return ResponseEntity.status(HttpStatus.CREATED) // SC 201
					.body(userService.signUpCandidate(details));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.CONFLICT) // SC 409
					.body(e.getMessage());
		}
	}

	/*
	 * Desc - Get User details by id URI - /users/{userId} Method - GET Request -
	 * user id (path variable) Successful resp - SC 200 + LoginDetails (entity)
	 * Error resp - SC 404 , error message - user id invalid
	 * 
	 */
	@GetMapping("/{userId}")
	public ResponseEntity<?> getUserDetails(@PathVariable Long userId)

	{
		System.out.println("in get user dtls " + userId);
		try {
			return ResponseEntity.ok(userService.getUserDetailsById(userId));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	/*
	 * Update user details (full name , password) Desc - Update User details by id
	 * Method - PUT | PATCH Request - user id (path variable) + request body (full
	 * name , password) Successful resp - SC 200 + Message Error resp - SC 404 ,
	 * error message - user id invalid
	 */
	@PutMapping("/{userId}")
	public ResponseEntity<?> updateUserDetails(@PathVariable Long userId,@RequestBody User details) {
		System.out.println("update "+userId+" "+details);
		try {
			return ResponseEntity.ok(userService.updateUserDetails(userId,details));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(e.getMessage());
					
		}
	}

	/*
	 * 4. Hard delete user details Desc - Hard delete User details by id Method -
	 * DELETE Request - user id (path variable) 
	 * Successful resp - SC 200 
	 * Error resp
	 * - SC 404 , error message - user id invalid
	 * 
	 */
	@DeleteMapping("/{userId}")
	public ResponseEntity<?> deleteUserDetails(@PathVariable Long userId)
	{
		System.out.println("in delete "+userId);
		try {
			userService.deleteUser(userId);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(e.getMessage());
		}
	}

}
