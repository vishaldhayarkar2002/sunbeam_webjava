package com.jobportal.dao;

import static com.jobportal.utils.HibernateUtils.getSessionFactory;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jobportal.entities.Company;

public class CompanyDaoImpl implements CompanyDao {

	@Override
	public Company getCompanyDetailsById(Long companyId) {
		Company company=null;
		// 1. Get Session from SessionFactory
		Session session = getSessionFactory().getCurrentSession();
		
		
		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		System.out.println("is connected " + session.isConnected());// true
		try {
			company=session.find(Company.class, companyId);//select - companies 
			//company : persistent
			company.getJobs().size();//select - jobs
			tx.commit();
			
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return company;//company : detached
	}
	
	@Override
	public Company getCompanyDetailsByIdWithJoinFetch(Long companyId) {
		Company company=null;
		String jpql="""
				select c from Company c 
				left join fetch c.jobs
				where c.id=:cid
				""";
		// 1. Get Session from SessionFactory
		Session session = getSessionFactory().getCurrentSession();
		
		
		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		System.out.println("is connected " + session.isConnected());// true
		try {
		company=session.createQuery(jpql,Company.class)
				.setParameter("cid",companyId)
				.getSingleResult();
			tx.commit();
			
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return company;//company : detached
	}

}
