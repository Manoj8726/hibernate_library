package com.example.demo.dao;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.demo.model.Member;

public class MemberDAO {

    private SessionFactory factory;

    public MemberDAO() {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Member.class)
                .buildSessionFactory();
    }

    public void saveMember(Member m) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.save(m);

        tx.commit();
        session.close();
    }

    public Member get(int id) {
        Session session = factory.openSession();
        Member m = session.get(Member.class, id);
        session.close();
        return m;
    }
}
