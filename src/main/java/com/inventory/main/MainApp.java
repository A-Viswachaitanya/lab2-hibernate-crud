package com.inventory.main;

import com.inventory.entity.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MainApp {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        session.beginTransaction();
        session.persist(new Product("Laptop", "Gaming laptop", 1200.0, 10));
        session.persist(new Product("Phone", "Smartphone", 800.0, 25));
        session.persist(new Product("Tablet", "Android tablet", 400.0, 15));
        session.getTransaction().commit();

        Product p = session.get(Product.class, 1);
        System.out.println("Retrieved: " + p);

        session.beginTransaction();
        p.setPrice(1100.0);
        p.setQuantity(12);
        session.getTransaction().commit();
        System.out.println("Updated: " + p);

        session.beginTransaction();
        Product toDelete = session.get(Product.class, 2);
        if (toDelete != null) {
            session.remove(toDelete);
        }
        session.getTransaction().commit();
        System.out.println("Deleted product with id 2");

        factory.close();
    }
}
