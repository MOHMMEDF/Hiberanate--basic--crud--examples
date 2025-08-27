package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DynamicQueryUsingnamedParameter {

	public static void main(String[] args) {

		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");
		
		EntityManager em=emf.createEntityManager();
		
		Query query=em.createNamedQuery("select s from student s where s.percentage=?perc");
		
		
		
	}
}
