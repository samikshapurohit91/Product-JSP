<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
    
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>List Products</title>
</head>
<body>

	<h2> Product List</h2>
	
	<table border="1">
	
		<tr>
		
			<th> ID </th>
			
			<th> Name </th>
			
			<th>Description </th>
			
			<th>Amount </th>
		
		
		</tr>
		
		<c:forEach var="product" items="${products}">
		
			<tr>
			
				<td> ${product.productId}</td>
				
				<td>${product.productName}</td>
				
				<td>${product.productDescription}</td>
				
				<td>${product.productAmount}</td>
				
			</tr>
			</c:forEach>
		
	
	
	
	
	</table>

</body>
</html>