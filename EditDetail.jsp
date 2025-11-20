<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang= "en">
<head>
<meta charset="ISO-8859-1">
<title>Edit Intern Details</title>
</head>
<style>
body{
	align-items:center;
	background-color: aqua;
	font-family: sans-serif;
	justify-content: center;
	height: 200vh;
	margin: 0;
	background-color: rgb(214, 214, 214);
	background-image: url('login.jpg');
	background-size: cover;
	background-position: center center;
	background-repeat: no-repeat;
	color: #333;
	display: flex;
	flex-direction: column;
	
}

.container{
	width: 550px;
	padding: 20px;
	border-radius: 10px;
	box-shadow: 0 0 10px rgba(0,0,1,0.5);
	background-color:white;
	text-align: center;
}

h1{
  background: Linear-gradient(to right, rgb(182, 244, 124), rgb(51, 139, 147));
  color: white;
  padding: 15px;
  text-align: center;
  width: 95%;
}

button {
    padding: 12px;
    cursor: pointer;
    background-color: #4CAF50;
    color: #fff;
    border: none;
    border-radius: 5px;
    font-size: 16px;
    transition: background-color 0.3s ease, transform 0.3s ease;
    text-align: center;
}

button:hover {
    background-color: #3e8e41;
    transform: scale(1.05);
}
</style>
<body>

<div class="container">
<h1>Edit Intern Details</h1>
<form action="updateServlet" method="post">
<c:if test="${internList!=null}">
<label for= "Email">Email ID:</label>
<input type="email" id="Email ID" name="Email ID" value="${internList.email}"><br>
<br>
<label for="Full name">Full Name:</label>
<input type="text" id="Name" name="Name" value="${internList.name}"><br>
<br>
<label for="Mobile No.">Phone No:</label>
<input type="tel" placeholder="WhatsApp" id="phoneNo" name="phoneNo" value="${internList.phoneNo}"><br>
<br>
<div>
Are you pursuing UG/PG course:
<label for="Yes">Yes</label>
<input type="radio" id="Yes" name="UG/PG" value="Yes" onclick="text(0)" checked>
<label for="No">No</label>
<input type="radio" id="No" name="UG/PG" value="No" onclick="text(1)">
</div>
<br>
<div id="Option1">
<label for="Current Semester">Current Semester:</label>
<input type="text" id="Current Semester" name="Current Semester" value="${internList.currentsem}">
</div>
<br>
<div id="Option2">
<label for="Year Of Passing">Year Of Passing:</label>
<input type="text" id="Year Of Passing" name="Year Of Passing" value="${internList.yearofpassing}">
</div>
<br>
<label for="Course name">Course Name:</label>
<input type="text" id="Course Name" name="Course Name" value="${internList.coursename}"><br>
<br>
<label for="Branch name">Branch Name:</label>
<input type="text" id="Branch Name" name="Branch Name" value="${internList.branch}"><br>
<br>
<label for="College">College:</label>
<input type="text" id="College" name="College" value="${internList.college}"><br>
<br>
<label for="Location Of College">Location Of College:</label>
<input type="text" id="Location Of College" name="Location Of College" value="${internList.collegelocation}"><br>
<br>
<div>
<label for="Internship Technology">Choose Technology For Internship:</label>
<select id="Internship Technology" name="Internship Technology">
<option selected value=" ">Select</option>
<option value="Python">Python</option>
<option value="Java Core">Java Core</option>
<option value="PowerBI">PowerBI</option>
<option value="AWS Cloud">AWS Cloud</option>
</select>
</div>
<br>
<div>
<label for="knowntech" id="knowntech">Your known Technologies:</label><br>
<input type="checkbox" id="React" name="React" value="React">
<label for="React">React</label>
<input type="checkbox" id="C++" name="C++" value="C++">
<label for="C++">C++</label>
<input type="checkbox" id="Java" name="Java" value="Java">
<label for="Java">Java</label>
<input type="checkbox" id="MySQL" name="MySQL" value="MySQL">
<label for="MySQL">MySQL</label><br>
<input type="checkbox" id="Other" name="Other" value="Other">
<label for="Other">Other</label> <input type="text" placeholder="Please Specify" id="Other" name="Other">
</div>
<br>
<div>
Referral (If any):
<label for="Yes">Yes</label>
<input type="radio" id="Yes" name="Referral" value="Yes" onclick="ext(0)" checked>
<label for="No">No</label>
<input type="radio" id="No" name="Referral" value="No" onclick="ext(1)">
</div>
<br>
<label for="Name Of Person">Name Of Person:</label>
<input type="text" id="Name Of Person" name="Name Of Person" value="${internList.nameofperson}">
<br><br>
<label for="Duration Of Internship">Duration Of Internship (Months):</label>
<input type="number" id="Duration Of Internship" name="Duration Of Internship" max="4" min="2" value="${internList.duration}"><br>
<br>
<label for="Start Date">Start Date:</label>
<input type="date" id="Start Date" name="Start Date" value="${internList.startingdate}">
<br>
<br>
<button type="submit">Save</button> 
<br>
</c:if>
  <c:if test="${internList==null}">
    <p>Error: Intern not found.</p>
  </c:if>
</form>
</div>
</body>
</html>