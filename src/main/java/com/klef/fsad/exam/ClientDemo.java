package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Ticket.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert record
        Ticket t = new Ticket();
        t.setId(1);
        t.setName("Movie Ticket");
        t.setDate("2026-03-12");
        t.setStatus("Booked");

        session.save(t);

        // HQL Update using positional parameters
        Query query = session.createQuery(
                "update Ticket set name=?1, status=?2 where id=?3");

        query.setParameter(1,"Concert Ticket");
        query.setParameter(2,"Confirmed");
        query.setParameter(3,1);

        query.executeUpdate();

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Record Inserted and Updated Successfully");
    }
}