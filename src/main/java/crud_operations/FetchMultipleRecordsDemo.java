
package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.List;


import entites.Student;

public class FetchMultipleRecordsDemo {

	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");//1st & 2 jdbc steps
		
		EntityManager em=emf.createEntityManager();//here steps 3 prepared and statement of jdbc crud operation methods
		
		/*  here as we know this is custom logic hibernate will not providee method for that but hibernate will
		provide 1 interface called ' Query ' in that we have method that is ' em.createQuery() ';
		
		in that we have to pass query which is static 
		
		
		/*/
		
		Query query=em.createQuery("select s from Student s");//here instead * put alias name & after Entityclass also
		
		//now to execute query we have method called ' query.getResultList() ' ;
		
		query.getResultList();//here it will return Student list form so we have to convert in that
		
		List<Student> student=query.getResultList();//return java.util.list<Generic> hibernate return this one
		
		//now to access traverse using for each loop
		
		for (Student data : student) {
			System.out.println(data);
		}
		
		
		//Now fetching name and percentage
		
		Query query1=em.createQuery("select s.name,s.percentage from Student s");//S capital of entity class
		
		
		query1.getResultList();//it return in the[] obj like {['jhon',88],['row',99],[...]} so we have to convert in array obj
		
		
		List<Object[]> result=query1.getResultList();//result variable mai store kiya
		
		//now to accesss for each
		
		for (Object[] objects : result) {
			
			//System.out.println(objects);//we have to convert in String or percen double format else it gives in object with add
			
			String name=(String)objects[0];//name downcasting to string so we can easily read
			
			Double percentage=(Double)objects[1];
			
			System.out.println("Name :"+name+" percentage"+percentage);
			
		}
		
		/*Explanation about this for loop
		 * 1. Context: What is query1.getResultList() returning?
You are executing this JPQL query:

java
Copy
Edit
Query query1 = em.createQuery("select s.name, s.percentage from Student s");
This tells JPA:

"Give me a list of results, each containing two fields: the name and percentage of a student."

So, query1.getResultList() returns a List<Object[]>, like this:

arduino
Copy
Edit
[
  ["john", 88.0],
  ["row", 99.0],
  ...
]
Each element of the list is an Object[] array — an array of Objects — where:

objects[0] = student name (e.g., "john")

objects[1] = student percentage (e.g., 88.0)

2. Explanation of the for-loop and indexing:
java
Copy
Edit
for (Object[] objects : result) {
    String name = (String) objects[0];        // [0] means first element: name
    Double percentage = (Double) objects[1];  // [1] means second element: percentage
    System.out.println("Name :" + name + " percentage" + percentage);
}
📌 Why objects[0]?
Because each row is an array of selected fields.

objects[0] → the first field of the SELECT query → s.name

objects[1] → the second field of the query → s.percentage

So objects[0] corresponds to s.name, and objects[1] to s.percentage.

3. Why do we need to downcast?
Because the array is of type Object[], all elements inside it are just considered Object type at compile-time.

But we know:

objects[0] is actually a String

objects[1] is actually a Double

So we need to downcast them to their actual types so we can use them properly:

java
Copy
Edit
String name = (String) objects[0];      // Convert Object to String
Double percentage = (Double) objects[1]; // Convert Object to Double
✅
		 * 
		 */
		
	}
}
