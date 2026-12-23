package com.jobportal.service;

import java.util.List;

import com.jobportal.entities.LoginDetails;

public interface UserService {
	List<LoginDetails> getAllUsers();
	//soft delete user details by id
	String softDeleteUserDetailsById(Long userId);
	String signUpCandidate(LoginDetails details);
}
