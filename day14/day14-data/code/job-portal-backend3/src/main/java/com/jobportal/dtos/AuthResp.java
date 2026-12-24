package com.jobportal.dtos;

import com.jobportal.entities.Role;

/*
 * (user id ,name, email , role ,
	 * message)
 */
public record AuthResp(Long userId, String fullName, String email, Role role, String message) {

}
