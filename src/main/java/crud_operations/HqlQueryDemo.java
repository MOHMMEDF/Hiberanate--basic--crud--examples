package crud_operations;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import entites.Student;

public class HqlQueryDemo {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");
		
		EntityManager em=emf.createEntityManager();
		
		//if we want to access a static query fetch upon a Student name
		
		
		Query query=em.createQuery("select s from Student s where s.name='Arman'");//fetching Arman all columns
		
		query.getResultList();//it return Student List because i'm fetching  entire so we have to write in that format
		
		List<Student> student=query.getResultList();
		
		//now accessing
		
		for (Student s : student) {
			
			System.out.println(s);
			
		
		
	}
		

		
	
	//Now suppose we want to fetch Student record percentage range b/w so its a static query because we specifying
		System.out.println("**************************************************************************************");
		Query query2=em.createQuery("select s from Student s where s.percentage between 88 and 100");
		
		
		query2.getResultList();//it will return student list we also write in that format
		
		List<Student> student2=query2.getResultList();
		
		//now accessing
		
		for (Student s2 : student2) {
			
			System.out.println(s2);
		}
					
	
	
	
	}
	
	
}