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
	s1.setS_id(101);
	s1.setS_name("raju");
	
	Student s2=new Student();
	s2.setS_id(1011);
	s2.setS_name("raju1");
	
	Student s3=new Student();
	s3.setS_id(1012);
	s3.setS_name("raju2");
	
	Student s4=new Student();
	s4.setS_id(1013);
	s4.setS_name("raju3");
	
	Course c1=new Course();
	c1.setC_id(201);
	c1.setC_name("Sudeep");
	
	Course c2=new Course();
	c2.setC_id(202);
	c2.setC_name("Sudeep1");
	
	
	Course c3=new Course();
	c3.setC_id(203);
	c3.setC_name("Sudeep2");
	
	
	
	
	List<Student> d1=new ArrayList<>();
	d1.add(s1);
	d1.add(s2);
	d1.add(s3);
	
	List<Course> l2 = new ArrayList<>();
	l2.add(c1);
	l2.add(c2);
	l2.add(c3);
	
	et.begin();
	em.persist(s1);
	em.persist(s2);
	em.persist(s3);
	em.persist(s4);
	em.persist(c1);
	em.persist(c2);
	em.persist(c3);
	et.commit();
	System.out.println("Done");
}
}
