package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Mainclass {
public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	Person p1 = new Person();
	p1.setP_id(101);
	p1.setP_name("Vedant");
	p1.setP_phno(7338609085L);
	
	Person p2 = new Person();
	p2.setP_id(102);
	p2.setP_name("Shivkumar");
	p2.setP_phno(7338609081L);
	
	 Pancard pc1= new Pancard();
	 pc1.setPan_no("AJBPK3104H");
	 
	 Pancard pc2= new Pancard();
	 pc2.setPan_no("AJBPK3105H");
	 
	 p1.setPc1(pc1);
     p2.setPc1(pc2); 

     pc1.setP1(p1);
     pc2.setP1(p2);
	 
	 
	 
	 et.begin();
	 em.persist(p1);
	 em.persist(p2);
	 em.persist(pc1);
	 em.persist(pc2);
	 et.commit();
	 System.out.println("Done");
	 
}
}
