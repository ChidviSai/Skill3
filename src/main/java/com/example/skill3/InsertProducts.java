package com.example.skill3;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProducts {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 65000, 5));
        session.save(new Product("Mobile", "Electronics", 35000, 10));
        session.save(new Product("Chair", "Furniture", 2500, 20));
        session.save(new Product("Table", "Furniture", 4500, 7));
        session.save(new Product("Pen", "Stationery", 20, 100));
        session.save(new Product("Notebook", "Stationery", 80, 60));
        session.save(new Product("Headphones", "Electronics", 3000, 15));

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully!");
    }
}
