package com.jobportal.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.ResourceAlreadyExists;
import com.jobportal.custom.exceptions.ResourceNotFoundException;
import com.jobportal.entities.User;
import com.jobportal.entities.Role;
import com.jobportal.repository.UserRepository;

import lombok.RequiredArgsConstructor;
@Service //spring bean - B.L
@Transactional(readOnly = true) //automatic tx management - read only
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;


	

	@Override
	
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findByStatusTrue();
	}




	@Override
	@Transactional
	public String softDeleteUserDetailsById(Long userId) {
		// 1. find user details by id
		User details=userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("user id invalid - details not found !!!!!"));
		//user id found => details : PERSISTENT (exists in L1 , exists in DB)
		//setter
		details.setStatus(false);//entity - marked for update
		return "Soft deleted user details ...";
	}




	@Override
	@Transactional
	public String signUpCandidate(User details) {
		// invoke dao's method
		//details - TRANSIENT
		//validate if the user exists by email ?
		if(userRepository.existsByEmail(details.getEmail()))
		{
			throw new ResourceAlreadyExists("User by email already Exists!!!!");
		}
		//set candidate role
		details.setRole(Role.ROLE_CANDIDATE);
		User persistentUser = userRepository.save(details);//PERSISTENT
		return "candidate registered with ID "+persistentUser.getId();
	}




	@Override
	public User getUserDetailsById(Long userId) {
		// TODO Auto-generated method stub
		return userRepository.findById(userId) //Optional<LoginDetails>
				.orElseThrow(() -> new ResourceNotFoundException("Invalid user id !!!"));
	}




	@Override
	@Transactional
	public String updateUserDetails(Long userId, User details) {
		// get user details
		User existingDetails=getUserDetailsById(userId);
		//=> success , existingDetails : persistent
		existingDetails.setFullName(details.getFullName());
		existingDetails.setPassword(details.getPassword());
		existingDetails.setPhone(details.getPhone());
		return "Updated user details ...";
	}



@Transactional
	@Override
	public void deleteUser(Long userId) {
		if(!userRepository.existsById(userId))
			throw new ResourceNotFoundException("Invalid user id!!!!");
		userRepository.deleteById(userId);
		
	}
	
	
	
	
	
	
	/*
	 * Spring supplied Tx manager 
	 * checks for runtime exception
	 * - yes -> tx.rollback() -> session.close() -> L1 cache is destroyed , db cn rets to Hikari CP
	 * - no -> tx.commit() -> session.flush() -> update -> sesison.close
	 * 
	 */
	
	
	

}
