package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        CustomerAccount ca = new CustomerAccount(
                "Madhuri",
                "Savings Account",
                new Date(),
                "ACTIVE",
                10000
        );

        session.save(ca);

        tx.commit();

        System.out.println("Record Inserted Successfully");



        // UPDATE RECORD
        Session session2 = sf.openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount obj = session2.get(CustomerAccount.class, 1);

        obj.setName("Ravi Kumar");
        obj.setStatus("INACTIVE");

        session2.update(obj);

        tx2.commit();

        System.out.println("Record Updated Successfully");

        session.close();
        session2.close();
        sf.close();
    }
}