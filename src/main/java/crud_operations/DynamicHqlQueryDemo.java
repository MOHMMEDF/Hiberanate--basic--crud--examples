package crud_operations;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import entites.Student;

public class DynamicHqlQueryDemo {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");
		
		EntityManager em=emf.createEntityManager();
		
		
		//now suppose we have to fetch dynamic query means by user choice not specifying value
		
		//there are 2 ways to fetch dynamic query
		
	// 1st way=> using positional delimiter '(?num) ' i.e ? is delimiter & num any number means which position u...
		
		Query query=em.createQuery("select s from Student s where s.name=?1");
		
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter name which one record u want:");
		
		String name=sc.nextLine();
		
		
		//now we have to set i method called ' queryParameter() '
		
		query.setParameter(1, name);
		
		query.getResultList();//return in student list so write in that format
		
		List<Student> student=query.getResultList();
		
		
		for (Student s : student) {
			
			System.out.println(s);
		}
		
		System.out.println("====================================2nd WAY======================================");
		//2nd way=> using named parameter(:name)
		Query query2=em.createQuery("select s from Student s where s.percentage between :perc1 and :perc2");
		
		Scanner sc1=new Scanner(System.in);
		
		System.out.println("Enter the lower limit :");
		Double per1=sc1.nextDouble();
		
		System.out.println("Enter the Upper limit :");
		Double per2=sc1.nextDouble();
		
		query2.setParameter("perc1", per1);
		query2.setParameter("perc2", per2);
		
		List<Student> result=query2.getResultList();
		
		for(Student s:result) {
			System.out.println(s);
		}
		
		
		
	}
}
