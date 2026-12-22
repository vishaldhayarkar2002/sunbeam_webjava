package com.jobportal.dao;

import java.util.List;

import com.jobportal.entities.LoginDetails;

public interface LoginDetailsDao {
//get all available users
	List<LoginDetails> getAllAvailableUsers();
}
