package com.config;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Student;

import jakarta.persistence.EntityTransaction;

public class HibernateConfig {
	
	public static void main(String args[]) {
	Configuration cfg = new Configuration();
	
	
	cfg.configure();
	
	SessionFactory sf = cfg.buildSessionFactory();
	
	Session ss = sf.openSession();
	
	Transaction tr =ss.beginTransaction();
	Student st = new Student();
	st.setId(1);
	st.setName("Swarupa");
	st.setMarks(41.23);
	
	
	ss.save(st);
     tr.commit();
	ss.close();
	
	
	System.out.println("Student saved");
	
	}
	
	
	
	
	

}
