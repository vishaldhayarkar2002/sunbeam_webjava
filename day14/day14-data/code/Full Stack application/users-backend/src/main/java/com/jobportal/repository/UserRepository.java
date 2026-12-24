package com.jobportal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entities.User;

public interface UserRepository extends JpaRepository<User,Long>{
//get all  users - inherited API
	//get all available users
	List<User> findByStatusTrue();
	//sign in - derived query
	Optional<User> findByEmailAndPassword(String em,String pwd);
	//validate if user exists by email
	boolean existsByEmail(String email);
	
}
