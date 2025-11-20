<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Admin Sign Up</title>
<link rel="stylesheet" type="text/css" href="SignUpStyle.css">
</head>
<body>
<div class="container">
<h1>Admin Sign Up</h1>
<a style="color rgb(128, 128, 255)" href="Admin.jsp">Already have an account? Login here</a><br><br>
<form action="LoginServlet" method="post">
<label for= "name">Name:</label>
<input type="text" id="name" name="name" required><br><br>
<label for= "username">Username:</label>
<input type="text" id="username" name="username" required><br><br>
<label for="password">Password:</label>
<input type="password" id="password" name="password" required><br><br>
<label for="confirmpassword">Confirm Password:</label>
<input type="password" id="confirmpassword" name="confirmpassword" required><br><br>
<button type="submit">SignUp</button><br><br>
<a href="index.html">Back to Home</a>
</form>
</div>
</body>
</html>
