<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Admin Login</title>
<link rel="stylesheet" type="text/css" href="AdminStyle.css">
</head>
<body>
<div class="container">
<h1>Admin Login</h1>
<a href="SignUp.jsp">Don't have an account? Sign up here</a><br><br>
<form action="LoginServlet" method="post">
<label for= "username">Username:</label>
<input type="text" id="username" name="username" required><br><br>

<label for="password">Password:</label>
<input type="password" id="password" name="password" required><br><br>

<button type="submit">Login</button>
<br><br>
<a href="index.html">Back to Home</a>

<%--Display a error message if login fails --%>
<% String error= request.getParameter("error");
if(error != null && error.equals("1")) { %>
<p style="color: red;">Invalid username or password. Please try again</p>
<% } %>
</form>
</div>
</body>
</html>