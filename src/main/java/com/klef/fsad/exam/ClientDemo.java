package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf =
        new Configuration().configure().buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        Payment p = new Payment();
        p.setName("Vyshnavi");
        p.setAmount(5000);
        p.setDate(new Date());
        p.setStatus("Completed");

        session.save(p);

        tx.commit();

        System.out.println("Payment Record Inserted");

        // Delete using HQL
        session = sf.openSession();
        tx = session.beginTransaction();

        String hql = "delete from Payment where id = :pid";

        Query q = session.createQuery(hql);
        q.setParameter("pid",1);

        int result = q.executeUpdate();

        tx.commit();

        System.out.println("Deleted Records: " + result);

        session.close();
        sf.close();
    }
}