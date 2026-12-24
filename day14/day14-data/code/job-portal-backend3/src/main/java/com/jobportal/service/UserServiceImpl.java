package com.jobportal.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.AuthenticationException;
import com.jobportal.dtos.AuthRequest;
import com.jobportal.dtos.AuthResp;
import com.jobportal.entities.LoginDetails;
import com.jobportal.repository.LoginDetailsRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	private final LoginDetailsRepository loginDetailsRepository;

	@Override
	public AuthResp authenticate(AuthRequest request) {
		// 1. invoke repo's method
		LoginDetails details = loginDetailsRepository
				.findByStatusTrueAndEmailAndPassword(request.email(), request.password())
				.orElseThrow(() -> new AuthenticationException("User unavailable or invalid email or password !!!!"));
		//2. => 
		/*
		 * (user id ,name, email , role ,
	 * message)
		 */
		return new AuthResp(details.getId(),details.getFullName(),details.getEmail(),details.getRole(),"Authentication Successful!!!!");
	}

}
