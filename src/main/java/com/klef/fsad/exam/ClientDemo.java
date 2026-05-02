package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

      
        Payment p = new Payment("Sahithi", new Date(), "SUCCESS", 5000);
        session.save(p);

        System.out.println("Record Inserted Successfully");

        tx.commit();

      
        session = factory.openSession();
        tx = session.beginTransaction();

        String hql = "DELETE FROM Payment WHERE id = :pid";
        Query query = session.createQuery(hql);
        query.setParameter("pid", 1); 

        int result = query.executeUpdate();

        System.out.println("Deleted Rows: " + result);

        tx.commit();

        session.close();
        factory.close();
    }
}