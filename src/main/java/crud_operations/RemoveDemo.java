package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entites.Student;

public class RemoveDemo {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");//here pass the persistence unit-name
		
		EntityManager em=emf.createEntityManager();//here step3 all crud operation are there
		
		EntityTransaction et=em.getTransaction();
		
		
		//if i want to remove id 102 then first find then remove
		
		Student s=em.find(Student.class, 102);
		
		et.begin();
		
		em.remove(s);
		
		et.commit();
		
		
		
	}
}
