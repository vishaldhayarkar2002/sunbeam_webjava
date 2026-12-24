package com.jobportal.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.custom.exceptions.ResourceAlreadyExists;
import com.jobportal.custom.exceptions.ResourceNotFoundException;
import com.jobportal.entities.LoginDetails;
import com.jobportal.entities.Role;
import com.jobportal.repository.LoginDetailsRepository;

import lombok.RequiredArgsConstructor;
@Service //spring bean - B.L
@Transactional(readOnly = true) //automatic tx management - read only
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final LoginDetailsRepository loginDetailsRepository;


	

	@Override
	
	public List<LoginDetails> getAllUsers() {
		// TODO Auto-generated method stub
		return loginDetailsRepository.findByStatusTrue();
	}

	@Override
	public LoginDetails getUserDetailsById(Long userId) {
		return loginDetailsRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User id invalid"));
	}

	@Override
	@Transactional
	public LoginDetails updateUserDetails(Long userId, LoginDetails details) {
		LoginDetails existingDetails = getUserDetailsById(userId);
		existingDetails.setFullName(details.getFullName());
		existingDetails.setEmail(details.getEmail());
		existingDetails.setPassword(details.getPassword());
		return existingDetails;
	}



	@Override
	@Transactional
	public String softDeleteUserDetailsById(Long userId) {
		// 1. find user details by id
		LoginDetails details=loginDetailsRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("user id invalid - details not found !!!!!"));
		//user id found => details : PERSISTENT (exists in L1 , exists in DB)
		//setter
		details.setStatus(false);//entity - marked for update
		return "Soft deleted user details ...";
	}

	@Override
	@Transactional
	public String hardDeleteUserDetailsById(Long userId) {
		if (!loginDetailsRepository.existsById(userId)) {
			throw new ResourceNotFoundException("User id invalid");
		}
		loginDetailsRepository.deleteById(userId);
		return "User deleted permanently";
	}




	@Override
	@Transactional
	public String signUpCandidate(LoginDetails details) {
		// invoke dao's method
		//details - TRANSIENT
		//validate if the user exists by email ?
		if(loginDetailsRepository.existsByEmail(details.getEmail()))
		{
			throw new ResourceAlreadyExists("User by email already Exists!!!!");
		}
		//set candidate role
		details.setRole(Role.ROLE_CANDIDATE);
		LoginDetails persistentUser = loginDetailsRepository.save(details);//PERSISTENT
		return "candidate registered with ID "+persistentUser.getId();
	}
	
	
	
	
	/*
	 * Spring supplied Tx manager 
	 * checks for runtime exception
	 * - yes -> tx.rollback() -> session.close() -> L1 cache is destroyed , db cn rets to Hikari CP
	 * - no -> tx.commit() -> session.flush() -> update -> sesison.close
	 * 
	 */
	
	
	

}
