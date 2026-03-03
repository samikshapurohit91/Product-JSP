package com.jsp.servlet;

import java.io.IOException;
import java.util.List;

import com.jsp.dao.ProductDAO;
import com.jsp.entity.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet ("/products")
public class ProductServlet extends HttpServlet{
	
	private ProductDAO productDAO = new ProductDAO();
	
	@Override
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException  {
		
		System.out.println("In Get Servlet request");
		
		List<Product> productList =  productDAO.getProductList();
		System.out.println("Product List Size "+ productList.size());	
		request.setAttribute("products", productList);
		request.getRequestDispatcher("listProducts.jsp").forward(request, response);
				
	}

}
