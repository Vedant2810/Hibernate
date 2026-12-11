package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Mainclass {
	public static void main(String[] args) {
		 EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		 //to load the persistence file we need to call persitence.create entity manager factory method this method receieve pesistence unit name as a input 
		 //entity manger factory is an heavy weight object it shall be created only once
		 //its an interface
		  EntityManager em= emf.createEntityManager();
		 //light weight object it can be created multiple times EntityManager is an interface
		 EntityTransaction et= em.getTransaction();
		 //Entity Transaction all the operations are performed by using transaction 
//		 Student s1 = new Student();
//		 //Create object
//		 s1.setStd_id(1);
//		 s1.setStd_name("Chinnu");
//		 s1.setStd_sec('A');
//		 
//		 // one more object
//		 Student s2 = new Student();
//		 s2.setStd_id(2);
//		 s2.setStd_name("Appu");
//		 s2.setStd_sec('B');
//		 //begin my transaction
//		 //
//		 et.begin();
//		 //add the data
//		 em.persist(s1);
//		 em.persist(s2);
//		 // to save the changes permenently in the database
//		 et.commit();
//		 System.out.println("Values Inserted");
		 
//		 //update the values
//		 Student s3=em.find(Student, s2)
		 
		 
		 //Update
		 //Student s3 = em.find(Student.class, et)
				 
	     //fetch
		 Student s4=em.find(Student.class, 1);
		 System.out.println(s4.getStd_id()+" "+s4.getStd_name()+" "+s4.getStd_sec());
		 et.begin();
		 em.persist(s4);
		 
		 //Delete
		 Student s5=em.find(Student.class, 2);
		 et.begin();
		 em.remove(s5);
		 et.commit();
		 System.out.println("Value Deleted");
		 
				 
	}

}
