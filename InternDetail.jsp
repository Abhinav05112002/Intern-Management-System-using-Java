<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Intern Details</title>
<style>
body{
  font-family: Arial, sans-serif;
  margin: 0;
  padding: 20px;

}

h1{
  background: Linear-gradient(to right, rgb(182, 244, 124), rgb(51, 139, 147));
  color: white;
  padding: 15px;
  text-align: center;
  width: 136%;
}

table{
    border-collapse: collapse;
    width: 130%;
}

th, td {
    padding: 10px;
    border: 1px solid #ddd;
    text-align: center;
}

th{
  background-color: #f5f5f5;
  font-weight: bold;
}

tbody tr:nth-child(even) {
  background-color: #f0f0f0;
}

button{
    padding: 3px;
    cursor: pointer;
    background-color: #4CAF50;
    color: #fff;
    border: none;
    border-radius: 5px;
    font-size: 14px;
    transition: background-color 0.3s ease, transform 0.3s ease;
}

button:hover {
    background-color: #3e8e41;
}
</style>
</head>
<body>
<h1>Intern Details</h1>
<form action="SearchServlet" method="post">
<label for="name">Search Intern:</label>
<input type="text" id="name" name="name" placeholder="Enter Intern Name">
<button type="submit">Search</button><br><br>
</form>
<table>
<thead>
<tr>
   <th>Email</th>
   <th>Name</th>
   <th>Mobile Number</th>
   <th>UG/PG Course</th>
   <th>CurrentSem</th>
   <th>Year Of Passing</th>
   <th>Course Name</th>
   <th>Branch</th>
   <th>College</th>
   <th>College Location</th>
   <th>TechInternship</th>
   <th>KnownTech</th>
   <th>Referral</th>
   <th>Name Of Person</th>
   <th>Duration(Months)</th>
   <th>Starting Date</th>
   <th>Action</th>
</tr>
</thead>
<tbody>
<c:forEach items="${internDetails}" var="obj">
<tr>
   <td><c:out value="${obj.email}"/></td>
   <td><c:out value="${obj.name}"/></td>
   <td><c:out value="${obj.phoneNo}"/></td>
   <td><c:out value="${obj.UGPGcourse}"/></td>
   <td><c:out value="${obj.currentsem}"/></td>
   <td><c:out value="${obj.yearofpassing}"/></td>
   <td><c:out value="${obj.coursename}"/></td>
   <td><c:out value="${obj.branch}"/></td>
   <td><c:out value="${obj.college}"/></td>
   <td><c:out value="${obj.collegelocation}"/></td>
   <td><c:out value="${obj.techinternship}"/></td>
   <td><c:out value="${obj.knowntech}"/></td>
   <td><c:out value="${obj.referral}"/></td>
   <td><c:out value="${obj.nameofperson}"/></td>
   <td><c:out value="${obj.duration}"/></td>
   <td><c:out value="${obj.startingdate}"/></td>
   <td><form action="DashboardServlet" method="post"> 
      <input type="hidden" name="name" value="${obj.name}"> <button type="submit">Delete</button>
      </form>
      &nbsp;
      <form action="ShowListServlet" method="post">
      <input type="hidden" name="update" value="${obj.name}"> <button type="submit">Edit</button>
      </form>
   </td>
</tr>    
</c:forEach>
</tbody>      
</table>
</body>
</html>