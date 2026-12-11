package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

//Many to One
public class Mainclass {
public static void main(String[] args) {
	EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
	EntityManager em= emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	Student s1 = new Student();
	s1.setStd_id(234);
	s1.setStd_name("Vedant");
	s1.setStd_sec('B');
	
	Student s2 = new Student();
	s2.setStd_id(2341);
	s2.setStd_name("Shivakumar");
	s2.setStd_sec('C');
	
	Student s3 = new Student();
	s3.setStd_id(2342);
	s3.setStd_name("Revanth");
	s3.setStd_sec('D');
	
	Trainer t1 = new Trainer();
	t1.setT_id(213);
	t1.setT_name("Sudeep");
	s1.setT1(t1);
	s2.setT1(t1);
	s3.setT1(t1);
	
	et.begin();
	em.persist(s1);
	em.persist(s2);
	em.persist(s3);
	em.persist(t1);
	et.commit();
	System.out.println("Done");
	
	
	
	
}
}
