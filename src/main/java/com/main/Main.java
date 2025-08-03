package com.main;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Address;
import com.entity.Candidate;

public class Main {
    public static void main(String[] args) {

        
        Configuration cfg = new Configuration().configure()
                .addAnnotatedClass(Candidate.class)
                .addAnnotatedClass(Address.class); 

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

       
        Address addr = new Address();
        addr.setCity("Shahada");
        addr.setState("Maharashtra");
        addr.setPincode("425409");

       
        Candidate c1 = new Candidate();
        c1.setName("Bhagyashri");
        c1.setAddress(addr);  

        
        session.save(c1);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Candidate with embedded address saved successfully!");
    }
}
