package com.kce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kce.bean.EventRegistration;
import com.kce.util.HibernateUtil;

public class EventRegistrationDAO {

	public void insertRegistration(EventRegistration registration) {
	    Session session = HibernateUtil.getSessionFactory2().openSession();
	    Transaction tx = session.beginTransaction();

	    session.save(registration);   // ✅ FIXED

	    tx.commit();
	    session.close();
	}

}
