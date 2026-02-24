package com.pa.hibernate_OneToOne;



import java.lang.foreign.AddressLayout;
import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.pa.entities.Address;
import com.pa.entities.Person;

public class Main 
{
    public static void main( String[] args )
    {
        Configuration cfg= new Configuration();
        cfg.configure("/com/pa/config/hibernate.cfg.xml");
        
        SessionFactory sessionFactory=cfg.buildSessionFactory();
        Session session= sessionFactory.openSession();
        Transaction transaction= session.beginTransaction();
        
        try {
//			Person person= new Person();
//			// we dont set id because we have use sequence generator in person entity class
//			person.setName("praveen");
//			person.setContactNumber(1234567890L);
//			person.setAge(36);
//			person.setDob(LocalDate.of(1990, 8, 19));
//			
//			
//			Address address= new Address();
//			// we dont set id because we have use sequence generator in address entity class
//			address.setPincode(1234567L);
//			address.setDistrict("Nashik");
//			address.setState("Maharashtra");
			
			Person person1= new Person();
			// we dont set id because we have use sequence generator in person entity class
			person1.setName("durgesh");
			person1.setContactNumber(9812345678L);
			person1.setAge(30);
			person1.setDob(LocalDate.of(1195, 11, 19));
			
			
			Address address1= new Address();
			// we dont set id because we have use sequence generator in address entity class
			address1.setPincode(1234567L);
			address1.setDistrict("Nashik");
			address1.setState("Maharashtra");
			
			// before saving person we set address details in person using the below method
//			person.setAddress(address);
//			session.save(person);
			
			person1.setAddress(address1);
			session.save(person1);
			transaction.commit();
			System.out.println("person details saved successfully");
			
		} catch (Exception e) {
			
			transaction.rollback();
			e.printStackTrace();
			System.out.println("Person deatils not saved due to some error");
		}
    }
}
