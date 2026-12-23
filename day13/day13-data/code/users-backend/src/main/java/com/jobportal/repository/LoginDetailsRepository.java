package com.jobportal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entities.LoginDetails;

public interface LoginDetailsRepository extends JpaRepository<LoginDetails,Long>{
//get all  users - inherited API
	//get all available users
	List<LoginDetails> findByStatusTrue();
	//sign in - derived query
	Optional<LoginDetails> findByEmailAndPassword(String em,String pwd);
	//validate if user exists by email
	boolean existsByEmail(String email);
	
}
