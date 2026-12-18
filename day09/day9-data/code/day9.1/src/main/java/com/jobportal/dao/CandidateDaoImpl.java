package com.jobportal.dao;

import static com.jobportal.utils.HibernateUtils.getSessionFactory;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jobportal.entities.Candidate;

public class CandidateDaoImpl implements CandidateDao {

	@Override
	public String signUp(Candidate candidate) {
		String mesg="Candidate sign up failed ";
		// 1. Get Session from SessionFactory
		Session session = getSessionFactory().getCurrentSession();
		
		
		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		System.out.println("is connected " + session.isConnected());// true
		try {
	//		session.persist(candidate.getMyDetails());//login details - parent
			session.persist(candidate);//child
			tx.commit();
			
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return mesg;
	}

}
