package com.jobportal.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jobportal.entities.LoginDetails;

@Repository //DAO layer spring bean
public class LoginDetailsDaoImpl implements LoginDetailsDao {
	//dependency 
	@Autowired //SC matches by data type
	private SessionFactory sessionFactory;
	

	@Override
	public List<LoginDetails> getAllAvailableUsers() {
		String jpql="select l from LoginDetails l where l.status=:sts";
		return sessionFactory.getCurrentSession()
				.createQuery(jpql,LoginDetails.class)
				.setParameter("sts",true)
				.getResultList();
	}

}
