package com.jsp.servlet;

import java.io.IOException;

import com.jsp.dao.ProductDAO;
import com.jsp.entity.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addProducts")
public class AddProductsServlet extends HttpServlet{
	
	private ProductDAO productDAO = new ProductDAO();
	
	@Override
	public void doGet(HttpServletRequest request , HttpServletResponse response) throws ServletException, IOException {
		System.out.println("In get - addProducts()");
		request.getRequestDispatcher("addProducts.jsp").forward(request, response);
		
	
	}

	
	@Override
	public void doPost(HttpServletRequest request , HttpServletResponse response) throws ServletException, IOException{
		System.out.println("In post - addProducts()");
		String name= request.getParameter("name");
		String description= request.getParameter("description");
		Double amount =Double.valueOf( request.getParameter("amount"));
		
		Product product = new Product(name, description,amount);
		
		
		productDAO.saveProduct(product);
		
		System.out.println("Product Saved");
		
		response.sendRedirect("/jspsept/products");
		//request.getRequestDispatcher("listProducts.jsp").forward(request, response);
		
		
		
	}
	

}
