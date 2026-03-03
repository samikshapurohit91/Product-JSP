package com.jsp.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jsp.entity.Product;
import com.jsp.util.Utility;


public class ProductDAO {

	
	 public List<Product> getProductList()  {
		 Session session = Utility.getOrCreate().openSession();
		 
		return  session.createQuery("FROM Product", Product.class).list();
		
	}
	 
	public void saveProduct(Product product) {
		Session session = Utility.getOrCreate().openSession();
		Transaction tx = session.beginTransaction();
		
		session.merge(product);
		
		tx.commit();
		
		session.close();
	}
}
