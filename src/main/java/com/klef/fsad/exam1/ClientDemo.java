package com.klef.fsad.exam1;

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
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // -------- INSERT --------
        Transaction tx = session.beginTransaction();

        Service s = new Service();
        s.setName("Cleaning");
        s.setDate(new Date());
        s.setStatus("Pending");


        
        tx.commit();

        System.out.println("Inserted Successfully");

        // -------- HQL UPDATE --------
        Transaction tx2 = session.beginTransaction();

        String hql = "update Service set name=:name, status=:status where id=:id";

        Query query = session.createQuery(hql);
        query.setParameter("name", "update hosting");
        query.setParameter("status", "INACTIVE");
        query.setParameter("id", 3);

        int rows = query.executeUpdate();

        tx2.commit();

        System.out.println("Rows Updated: " + rows);

        session.close();
        sf.close();
    }
}