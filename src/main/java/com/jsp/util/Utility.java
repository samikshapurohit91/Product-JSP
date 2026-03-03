package com.jsp.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Utility {

	
	private static SessionFactory sessionFactory;
	
	public static SessionFactory getOrCreate() {
		
		if(sessionFactory!=null) {
			return sessionFactory;
		}
		else {
		   SessionFactory sessionFactory =new Configuration().configure().buildSessionFactory();
		   return sessionFactory;
		}
		
	}
}
