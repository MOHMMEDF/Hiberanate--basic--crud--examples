package crud_operations;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class FetchMultipleColumnsDemo {

	public static void main(String[] args) {
		
EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");//1st & 2 jdbc steps
		
		EntityManager em=emf.createEntityManager();//here steps 3 prepared and statement of jdbc crud operation methods
		
		Query query=em.createQuery("select s.name,s.percentage from Student s");
		List<Object[]> result=query.getResultList();//{  [john,85],[virat,75] ,...[]  }
		
		//now from this object in for loop we hv to convert name i.e [0] in string
		//and percentage in double i.e result[1]
		
		for(Object[] obj:result) {
			Double percentage=(Double)obj[1];//converted percentage into double
						String name=(String)obj[0];//converted into string name i.e obj[0]

			System.out.println("Name :"+name+" "+ "percentage :"+  percentage);
			//   System.out.println(obj); =>it will print like packageName.classnameAlphanumericvalue
			//thats why we r converting  object according to that datatype to make it readable format
	}
	}
}
