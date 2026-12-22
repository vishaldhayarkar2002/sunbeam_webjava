package com.jobportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobportal.dao.LoginDetailsDao;
import com.jobportal.entities.LoginDetails;
@Service //spring bean - B.L
@Transactional(readOnly = true) //automatic tx management
public class UserServiceImpl implements UserService {
	//depcy
	@Autowired
	private LoginDetailsDao  loginDetailsDao;

	@Override
	
	public List<LoginDetails> getAllUsers() {
		// TODO Auto-generated method stub
		return loginDetailsDao.getAllAvailableUsers();
	}

}
