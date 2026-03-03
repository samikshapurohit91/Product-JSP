<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Add product</title>
</head>
<body>
	
	<h2> Add product form</h2>
	
	<form method="post" action="addProducts">
		
		ProductName : <input type="text" name="name" ><br>
		ProductDescription : <input type="text" name="description" ><br>
		ProductAmount : <input type="Number" name="amount" ><br>
		
		<input type ="submit" value ="Add Product">
	
	
	 </form>

</body>
</html>