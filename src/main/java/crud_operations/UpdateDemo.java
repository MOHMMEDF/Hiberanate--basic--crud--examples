package crud_operations;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entites.Student;

public class UpdateDemo {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("demo");//pass here persistence unit name
		
		EntityManager em=emf.createEntityManager();//step 3 will done ststement&prepared statement of jdbc
		
		EntityTransaction et=em.getTransaction();
		
		//we have to ways 1st way creating new object
		
		//we have to change name ' ROhit ' to ' Ahmed ' so directly after id give replace name
		
		Student s1=new Student(101, "ahmed", 88.9);
		
		// after that write et.begin() &et.commit in between we have to merge of em object
		
		et.begin();
		
		em.merge(s1);
		
		et.commit();
		
		//2nd way to update=>finding the existing record .find()method present in Entitymanager 
		
		
		Student s2=em.find(Student.class, 102);//we have to update percentage from ' 88 ' to ' 60 '
		
		s2.setPercentage(60.0);//if getter and setter is there then setPercentage all methods it sugeest else not
		
		
		//now merge it in b/w et.begin() & et.commit()
		
		
		et.begin();
		
		em.merge(s2);
		
		et.commit();
		
		//,merge() method has 2 behavior if record exist whatever id primary key is passing then it will update
		// if record is not  exists then it will insert new record
		
		//see record 110 is not there see it will create new record while creating new object
		
		Student s3=new Student(110, "Arman", 87.0);
		
		et.begin();
		
		em.merge(s3);
		
		et.commit();
		
		
		
		
		/*
		 * here not insert new record if find method is used gives error null entity
		 
		Student s4=em.find(Student.class, 200);
		
		et.begin();
		
		em.merge(s4);
		
		et.commit();
		
		*/
		
		
		
	}
	
}
