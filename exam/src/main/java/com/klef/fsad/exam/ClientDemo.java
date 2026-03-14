package com.klef.fsad.exam;

import java.util.Date;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Payment p = new Payment(101,"Mani",new Date(),"Completed");

        session.save(p);

        tx.commit();

        System.out.println("Record Inserted Successfully");

        session.close();

        deletePayment(101);
    }

    public static void deletePayment(int pid) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        String hql = "delete from Payment where id = :pid";

        Query q = session.createQuery(hql);
        q.setParameter("pid", pid);

        int result = q.executeUpdate();

        tx.commit();

        System.out.println(result + " Record Deleted");

        session.close();
    }
}