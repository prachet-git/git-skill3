package com.lab3.demo;

import java.util.List;

import org.hibernate.*;

import com.lab3.entity.Product;
import com.lab3.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            // Task 3a
            sortProductsByPriceAscending(session);

            // Task 3b
            sortProductsByPriceDescending(session);

            // Task 4
            sortProductsByQuantityDescending(session);

            // Task 5a
            getFirstThreeProducts(session);

            // Task 5b
            getNextThreeProducts(session);

            // Task 6a
            countTotalProducts(session);

            // Task 6b
            countProductsInStock(session);

            // Task 6c
            countProductsByDescription(session);

            // Task 6d
            findMinMaxPrice(session);

            // Task 7
            groupProductsByDescription(session);

            // Task 8
            filterProductsByPriceRange(session, 20.0, 100.0);

            // Task 9a
            findProductsStartingWith(session, "D");

            // Task 9b
            findProductsEndingWith(session, "p");

            // Task 9c
            findProductsContaining(session, "Desk");

            // Task 9d
            findProductsByNameLength(session, 5);

        } finally {
            session.close();
            factory.close();
        }
    }

    private static void sortProductsByPriceAscending(Session session) {
        System.out.println("\nProducts sorted by price (ascending):");

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void sortProductsByPriceDescending(Session session) {
        System.out.println("\nProducts sorted by price (descending):");

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.price DESC", Product.class);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void sortProductsByQuantityDescending(Session session) {
        System.out.println("\nProducts sorted by quantity (descending):");

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.quantity DESC", Product.class);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void getFirstThreeProducts(Session session) {
        System.out.println("\nFirst 3 products:");

        Query<Product> query = session.createQuery(
                "FROM Product", Product.class);

        query.setMaxResults(3);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void getNextThreeProducts(Session session) {
        System.out.println("\nNext 3 products:");

        Query<Product> query = session.createQuery(
                "FROM Product", Product.class);

        query.setFirstResult(3);
        query.setMaxResults(3);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void countTotalProducts(Session session) {
        Long count = session.createQuery(
                "SELECT COUNT(*) FROM Product", Long.class)
                .uniqueResult();

        System.out.println("\nTotal number of products: " + count);
    }

    private static void countProductsInStock(Session session) {
        Long count = session.createQuery(
                "SELECT COUNT(*) FROM Product p WHERE p.quantity > 0", Long.class)
                .uniqueResult();

        System.out.println("Products in stock: " + count);
    }

    private static void countProductsByDescription(Session session) {
        System.out.println("\nCount of products by description:");

        Query<Object[]> query = session.createQuery(
                "SELECT p.description, COUNT(*) FROM Product p GROUP BY p.description",
                Object[].class);

        List<Object[]> results = query.list();

        for (Object[] row : results) {
            System.out.println(row[0] + " : " + row[1]);
        }
    }

    private static void findMinMaxPrice(Session session) {
        Object[] result = session.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p",
                Object[].class)
                .uniqueResult();

        System.out.println("\nMinimum price: " + result[0]);
        System.out.println("Maximum price: " + result[1]);
    }

    private static void groupProductsByDescription(Session session) {
        System.out.println("\nProducts grouped by description:");

        Query<Object[]> query = session.createQuery(
                "SELECT p.description, COUNT(*) FROM Product p GROUP BY p.description",
                Object[].class);

        List<Object[]> results = query.list();

        for (Object[] row : results) {
            System.out.println(row[0] + " : " + row[1]);
        }
    }

    private static void filterProductsByPriceRange(Session session, double min, double max) {
        System.out.println("\nProducts with price between " + min + " and " + max);

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.price BETWEEN :min AND :max",
                Product.class);

        query.setParameter("min", min);
        query.setParameter("max", max);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void findProductsStartingWith(Session session, String letter) {
        System.out.println("\nProducts starting with " + letter);

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern",
                Product.class);

        query.setParameter("pattern", letter + "%");

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void findProductsEndingWith(Session session, String letter) {
        System.out.println("\nProducts ending with " + letter);

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern",
                Product.class);

        query.setParameter("pattern", "%" + letter);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void findProductsContaining(Session session, String text) {
        System.out.println("\nProducts containing '" + text + "'");

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.name LIKE :pattern",
                Product.class);

        query.setParameter("pattern", "%" + text + "%");

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void findProductsByNameLength(Session session, int length) {
        System.out.println("\nProducts with name length " + length);

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE LENGTH(p.name) = :len",
                Product.class);

        query.setParameter("len", length);

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
