package com.jobportal.service;

import java.util.List;

import com.jobportal.entities.User;

public interface UserService {
	List<User> getAllUsers();
	//soft delete user details by id
	String softDeleteUserDetailsById(Long userId);
	String signUpCandidate(User details);
	//get existing user details by id
	User getUserDetailsById(Long userId);
	
	String updateUserDetails(Long userId, User details);
	void deleteUser(Long userId);
}
