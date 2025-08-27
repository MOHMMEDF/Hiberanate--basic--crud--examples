package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entites.Student;

public class InsertDemo {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");//load the driver&connection done
		
		EntityManager em=emf.createEntityManager();//here jdbc next steps do that is prepared statement or statement
		
		EntityTransaction et=em.getTransaction();//for DML query insert update delete
		
		System.out.println(em);
		
		Student s1=new Student(101, "ROhit", 68.9);
		Student s2=new Student(102, "Virat", 88.0);
		Student s3=new Student(103, "Java", 98.9);
		
		et.begin();
		
		em.persist(s1);
		em.persist(s2);
		em.persist(s3);
		
		et.commit();
		
	}
}
