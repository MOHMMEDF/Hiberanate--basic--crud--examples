package crud_operations;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import entites.Student;


public class FetchSingleColumnDemo {

	public static void main(String[] args) {
		
	
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");
	
	EntityManager em=emf.createEntityManager();
	
	//want to fetch of all names of Student entity means name column i.e single column
	
	
	Query query=em.createQuery("select s.name from Student s");
	
	query.getResultList();//it return in Student list we have to convert in that form name is String so
	
	List<String> student=query.getResultList();//because name in String format
	
	
	
	for (String s : student) {
		
		System.out.println(s);
	}
	
	
	//similar way if we want to access percentage the we write query for percentage single column
	
	Query query2=em.createQuery("select s.percentage from Student s");
	
	
	query2.getResultList();//it will return in Student list & we have to write in that format 
	
	List<Double> s2=query2.getResultList();//because percentage is in Double data type format
	
	System.out.println("******************************************************************************************");
	
	for (Double percentage : s2) {
		
		System.out.println(percentage);
	}
	
	
	}
	
	
}
