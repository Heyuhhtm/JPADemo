package com.uttam.JPADemo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class AppTest {

    public static void main(String[] args) {

    	
    	Alien a = new Alien();
    	a.setAid(105);
    	a.setName("Notty");
    	a.setColor("Navy");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Pu");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
       em.persist(a);
       em.getTransaction().commit();

        System.out.println(a);
    }
}