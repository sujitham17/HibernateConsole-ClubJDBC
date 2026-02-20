package com.kce.service;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kce.bean.EventRegistration;
import com.kce.bean.Member;
import com.kce.dao.EventRegistrationDAO;
import com.kce.dao.MemberDAO;
import com.kce.util.HibernateUtil;

public class ClubService {

    public boolean registerNewMember(Member m) throws Exception {

        Session session = HibernateUtil.getSessionFactory1().openSession();
        Transaction tx = session.beginTransaction();

        try {
            MemberDAO dao = new MemberDAO();

            if (dao.findMemberById(m.getMemberID(), session) != null) {
                System.out.println("Member Already Exists");
                return false;
            }

            m.setStatus("ACTIVE");
            dao.insertMember(m, session);

            tx.commit();
            return true;

        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public boolean registerMemberForEvent(EventRegistration r) throws Exception {

        Session session = HibernateUtil.getSessionFactory2().openSession();
        Transaction tx = session.beginTransaction();

        try {
            r.setAttendanceStatus("REGISTERED");
            r.setResultStatus(null);

            EventRegistrationDAO dao = new EventRegistrationDAO();
            dao.insertRegistration(r);

            tx.commit();
            return true;

        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
