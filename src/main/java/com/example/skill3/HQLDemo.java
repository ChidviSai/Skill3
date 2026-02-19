package com.example.skill3;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class HQLDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.println("\n--- Sort by Price Ascending ---");
        Query<Product> q1 = session.createQuery("from Product order by price asc", Product.class);
        q1.list().forEach(System.out::println);

        System.out.println("\n--- Sort by Price Descending ---");
        Query<Product> q2 = session.createQuery("from Product order by price desc", Product.class);
        q2.list().forEach(System.out::println);

        System.out.println("\n--- Sort by Quantity Highest First ---");
        Query<Product> q3 = session.createQuery("from Product order by quantity desc", Product.class);
        q3.list().forEach(System.out::println);

        System.out.println("\n--- Pagination: First 3 Products ---");
        Query<Product> q4 = session.createQuery("from Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);
        q4.list().forEach(System.out::println);

        System.out.println("\n--- Pagination: Next 3 Products ---");
        Query<Product> q5 = session.createQuery("from Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);
        q5.list().forEach(System.out::println);

        System.out.println("\n--- Aggregate Queries ---");

        Long total = session.createQuery("select count(*) from Product", Long.class).uniqueResult();
        System.out.println("Total Products: " + total);

        Long inStock = session.createQuery("select count(*) from Product where quantity > 0", Long.class).uniqueResult();
        System.out.println("Products In Stock: " + inStock);

        List<Object[]> groupedCount =
                session.createQuery("select description, count(*) from Product group by description").list();

        System.out.println("\n--- Count Grouped by Description ---");
        for (Object[] obj : groupedCount) {
            System.out.println(obj[0] + " → " + obj[1]);
        }

        Object[] minMax =
                (Object[]) session.createQuery("select min(price), max(price) from Product").uniqueResult();

        System.out.println("Min Price: ₹" + minMax[0]);
        System.out.println("Max Price: ₹" + minMax[1]);

        System.out.println("\n--- Group By Description ---");
        List<Object[]> groups =
                session.createQuery("select description, count(*) from Product group by description").list();

        for (Object[] g : groups) {
            System.out.println(g[0] + " → " + g[1]);
        }

        System.out.println("\n--- Filter Price Between 1000 and 50000 ---");
        Query<Product> q6 =
                session.createQuery("from Product where price between 1000 and 50000", Product.class);
        q6.list().forEach(System.out::println);

        System.out.println("\n--- LIKE Queries ---");

        System.out.println("Names starting with 'L'");
        session.createQuery("from Product where name like 'L%'").list()
                .forEach(System.out::println);

        System.out.println("Names ending with 'e'");
        session.createQuery("from Product where name like '%e'").list()
                .forEach(System.out::println);

        System.out.println("Names containing 'oo'");
        session.createQuery("from Product where name like '%oo%'").list()
                .forEach(System.out::println);

        System.out.println("Names with exact length 5");
        session.createQuery("from Product where length(name)=5").list()
                .forEach(System.out::println);

        session.close();
    }
}
