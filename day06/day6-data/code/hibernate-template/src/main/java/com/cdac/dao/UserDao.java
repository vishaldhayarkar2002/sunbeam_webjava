package com.cdac.dao;

import com.cdac.entities.User;

public interface UserDao {
//add a method for candidate signup
	String signUpCandidate(User newUser);
	//add a method for getting user details by id
	User findByPrimaryKey(Long userId);
}
