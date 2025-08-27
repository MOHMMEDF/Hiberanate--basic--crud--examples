package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entites.Student;

public class FetchDemo {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");
		
		EntityManager em=emf.createEntityManager();//here all methods are present CRud
		
		
		Student s=em.find(Student.class, 101);//it will return Student object format because will specifying Student class in find()
		
		if (s!=null) {
			System.out.println(s);
		} else {
System.out.println("Record is not exists...!");
		}
		
		//Agar toString() method override nhi kiya toh packagename.classname@alphanumeric value print karega
		
		//toh make it in readable format override in entites class
	}
}
