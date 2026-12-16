package com.cdac.dao;

import java.time.LocalDate;
import java.util.List;

import com.cdac.dtos.UserDetails;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;

public interface UserDao {
//add a method for candidate signup
	String signUpCandidate(User newUser);
	//add a method for getting user details by id
	User findByPrimaryKey(Long userId);
	//get all users
	List<User> getAllUsers();
	//user sign in
	User signIn(String email,String password);
	//get full names of users under specific role
	List<String> findFullNamesByRole(UserRole role);
	//get projection(id , fullnames, dob) for users by role
	List<UserDetails> findSelectedDetails(UserRole role);
	//apply discount - bulk
	String applyBulkDiscount(UserRole role1,LocalDate date,Integer discount);
	//hard delete user details by email
	String deleteByEmail(String email1);
}
