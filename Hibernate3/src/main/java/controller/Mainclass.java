package controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Mainclass {
public static void main(String[] args) {
	EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
	EntityManager em= emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	Student s1=new Student();
	s1.setStd_id(101);
	s1.setStd_name("raju");
	
	Student s2=new Student();
	s2.setStd_id(1011);
	s2.setStd_name("raju1");
	
	Student s3=new Student();
	s3.setStd_id(1012);
	s3.setStd_name("raju2");
	
	Student s4=new Student();
	s4.setStd_id(1013);
	s4.setStd_name("raju3");
	
	Trainer t1=new Trainer();
	t1.setT_id(201);
	t1.setT_name("Sudeep");
	
	List<Student> l1 = new ArrayList<>();
	l1.add(s1);
	l1.add(s2);
	l1.add(s3);
	
	
	et.begin();
	em.persist(s1);
	em.persist(s2);
	em.persist(s3);
	em.persist(s4);
	em.persist(t1);
	et.commit();
	System.out.println("Done");
	
    
	
}
}
