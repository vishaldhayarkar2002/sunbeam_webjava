package com.cdac.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cdac.dtos.UserDetails;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;

import static com.cdac.utils.HibernateUtils.getFactory;

import java.time.LocalDate;
import java.util.List;

public class UserDaoImpl implements UserDao {

	@Override
	public String signUpCandidate(User newUser) {
		String mesg = "Candidate Registration Failed!!!!";
		// 1. Get Session from SessionFactory
		Session session = getFactory().getCurrentSession();
		Session session2 = getFactory().getCurrentSession();
		System.out.println(session == session2);// true
		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		System.out.println("is connected " + session.isConnected());// true
		try {
			session.persist(newUser);
			tx.commit();
			mesg = "Candidate registered with ID" + newUser.getUserId();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		System.out.println("is connected " + session.isConnected());// false
		return mesg;
	}

	@Override
	public User findByPrimaryKey(Long userId) {
		User user = null;
		Session session = getFactory().getCurrentSession();

		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		try {
			user = session.find(User.class, userId);
			user = session.find(User.class, userId);
			user = session.find(User.class, userId);
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return user;
	}

	@Override
	public List<User> getAllUsers() {
		String jpql="select u from User u";
		List<User> users=null;
		Session session = getFactory().getCurrentSession();

		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		try {
			users=session.createQuery(jpql, User.class)
					.getResultList();
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return users;
	}

	@Override
	public User signIn(String email1, String password1) {
		User user=null;//user - doesn't exist in heap
		Session session = getFactory().getCurrentSession();
		String jpql="select u from User u where u.email=:em and u.password=:pass";
		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		try {
			user=session.createQuery(jpql, User.class) //Query
					.setParameter("em",email1)//Query
					.setParameter("pass",password1)
					.getSingleResult();
			//user - PERSISTENT (exists in L1, exists in DB)
			user.setPassword("123456");//modified the state PERSISTENT entity
		//	session.evict(user);//user - DETACHED
			tx.commit();
			/*
			 * session.flush() -> auto dirty checking -> updated entity state
			 * DML : update -> session.close()
			 * db cn rets to DBCP & L1 cache is destroyed 
			 */
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		//user - detached 
		user.setPassword("9999999999");
		return user;//user - DETACHED from L1 
	}

	@Override
	public List<String> findFullNamesByRole(UserRole role1) {
		List<String> fullNames=null;
		Session session = getFactory().getCurrentSession();
		String jpql="select u.fullName from User u where u.role=:rl";

		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		try {
			fullNames=session.createQuery(jpql,String.class)
			.setParameter("rl",role1)
			.getResultList();
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return fullNames;
	}
	
	@Override
	public List<UserDetails> findSelectedDetails(UserRole role1) {
		List<UserDetails> details=null;
		Session session = getFactory().getCurrentSession();
		String jpql="select new com.cdac.dtos.UserDetails(u.userId,u.fullName,u.dob) from User u where u.role=:rl";

		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		try {
			details=session.createQuery(jpql,UserDetails.class)
			.setParameter("rl",role1)
			.getResultList();
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return details;
	}

	@Override
	public String applyBulkDiscount(UserRole role1, LocalDate date1, Integer discount) {
		String mesg="bulk updation failed....";
		String jpql="update User u set u.regAmount=u.regAmount-:disc where u.role=:rl and u.dob < :date";
		Session session = getFactory().getCurrentSession();

		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		try {
			int updateCount=session.createMutationQuery(jpql)
					.setParameter("disc", discount)
					.setParameter("rl",role1)
					.setParameter("date",date1)
					.executeUpdate();
			tx.commit();//1 - update
			mesg="Applied discount to "+updateCount+" users";
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		return mesg;
	}

	@Override
	public String deleteByEmail(String email1) {
		String mesg="deletion failed";
		String jpql="select u from User u where u.email=:em";
		User user=null;
		Session session = getFactory().getCurrentSession();

		// 2. Begin Transaction
		Transaction tx = session.beginTransaction();
		try {
			user=session.createQuery(jpql,User.class)
					.setParameter("em",email1)
					.getSingleResult();
			//user : PERSISTENT
			session.remove(user);//user - REMOVED (not yet removed from L1 and DB)
			tx.commit();
			/*
			 * session.flush() -> auto dirty checking -> DML : delete=> removed from DB
			 * session.close() -> L1 cache is destroyed (entity removed from L1)
			 * Db cn rets to DBCP -> session is destroyed
			 */
			mesg="deleted successfully";
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller
			throw e;
		}
		//user : TRANSIENT
		return mesg;
	}//user : DOES NOT exist
	
	
	
	
	
	

}
