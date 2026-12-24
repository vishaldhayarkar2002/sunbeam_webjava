package com.jobportal.service;

import com.jobportal.dtos.AuthRequest;
import com.jobportal.dtos.AuthResp;

public interface UserService {
	//add a method for user authentication
	AuthResp authenticate(AuthRequest request);

	
}
