package com.jobportal.service;

import java.util.List;

import com.jobportal.entities.LoginDetails;

public interface UserService {
	List<LoginDetails> getAllUsers();
	LoginDetails getUserDetailsById(Long userId);
	LoginDetails updateUserDetails(Long userId, LoginDetails details);
	//soft delete user details by id
	String softDeleteUserDetailsById(Long userId);
	String hardDeleteUserDetailsById(Long userId);
	String signUpCandidate(LoginDetails details);
}
