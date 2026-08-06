package com.mavenExample.hibernateJPA;



import entity.Customer;
import entity.Delivery;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("myPU");

        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Customer customer = new Customer("Anugya");

        Delivery d1 = new Delivery("Laptop");
        Delivery d2 = new Delivery("Mobile");
        Delivery d3 = new Delivery("Books");

        customer.addDelivery(d1);
        customer.addDelivery(d2);
        customer.addDelivery(d3);

        em.persist(customer);

        em.getTransaction().commit();

        em.close();
        emf.close();

        System.out.println("Data Saved Successfully");
    }
}
