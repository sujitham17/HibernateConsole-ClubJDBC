package com.kce.dao;

import org.hibernate.Session;
import com.kce.bean.Member;

public class MemberDAO {

    public Member findMemberById(String id, Session session) {
        return session.get(Member.class, id);
    }

    public void insertMember(Member m, Session session) {
        session.persist(m);
    }
}
