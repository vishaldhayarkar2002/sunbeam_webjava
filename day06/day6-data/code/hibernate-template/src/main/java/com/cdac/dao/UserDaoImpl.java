package com.cdac.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cdac.entities.User;
import static com.cdac.utils.HibernateUtils.getFactory;

public class UserDaoImpl implements UserDao {

	@Override
	public String signUpCandidate(User newUser) {
		String mesg="Candidate Registration Failed!!!!";
		// 1. Get Session from SessionFactory
		Session session=getFactory().getCurrentSession();
		Session session2=getFactory().getCurrentSession();
		System.out.println(session==session2);//true
		//2. Begin Transaction
		Transaction tx=session.beginTransaction();
		System.out.println("is connected "+session.isConnected());//true
		try {
			session.persist(newUser);
			tx.commit();
			mesg="Candidate registered with ID"+newUser.getUserId();
		}catch (RuntimeException e) {
			if(tx != null) {
				tx.rollback();
			}
			//re throw the same exception to the caller
			throw e;
		}
		System.out.println("is connected "+session.isConnected());//false
		return mesg;
	}

	@Override
	public User findByPrimaryKey(Long userId) {
		User user=null;
		Session session=getFactory().getCurrentSession();
		
		//2. Begin Transaction
		Transaction tx=session.beginTransaction();
		try {
			user=session.find(User.class, userId);
			user=session.find(User.class, userId);
			user=session.find(User.class, userId);
			tx.commit();
		}catch (RuntimeException e) {
			if(tx != null) {
				tx.rollback();
			}
			//re throw the same exception to the caller
			throw e;
		}
		return user;
	}
	

}
