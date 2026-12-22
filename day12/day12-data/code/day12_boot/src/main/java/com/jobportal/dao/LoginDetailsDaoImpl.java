package com.jobportal.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.jobportal.entities.LoginDetails;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;

@Repository //DAO layer spring bean
@RequiredArgsConstructor
public class LoginDetailsDaoImpl implements LoginDetailsDao {
	//dependency 
	
	private final EntityManager manager;
	
@Override
	public List<LoginDetails> getAllAvailableUsers() {
		String jpql="select l from LoginDetails l where l.status=:sts";
		return manager
				.createQuery(jpql,LoginDetails.class)
				.setParameter("sts",true)
				.getResultList();
	}

}
