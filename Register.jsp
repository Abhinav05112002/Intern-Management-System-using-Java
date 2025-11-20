<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Registration</title>
<link rel="stylesheet" type="text/css" href="RegisterStyle.css">
<script>
function text(x){
	if(x==0) document.getElementById("Option1").style.display="block";
	else document.getElementById("Option1").style.display="none";
	return;
}
</script>

<script>
function ext(x){
	if(x==0) document.getElementById("Style1").style.display="block";
	else document.getElementById("Style1").style.display="none";
	return;
}
</script>
</head>
<body>
<div class="container">

<% String rs= request.getParameter("registration");
if(rs != null && rs.equals("success")) { %>
<p style="color: green;">Registration Successful!! Our team will contact you soon...</p>
<% } %>

<% String error= request.getParameter("error");
if(error != null && error.equals("1")) { %>
<p style="color: red;">Intern already exists! Please try again...</p>
<% } %>

<h1>Intern Registration</h1>
<form action="RegisterServlet" method="post">
<label for= "Email">Email ID:</label>
<input type="email" id="Email ID" name="Email ID" required><br>
<br>
<label for="Full name">Full Name:</label>
<input type="text" id="Name" name="Name" required><br>
<br>
<label for="Mobile No.">Phone No:</label>
<input type="tel" placeholder="WhatsApp" id="Mobile No" name="Mobile No" required><br>
<br>
<div>
Are you pursuing UG/PG course:
<label for="Yes">Yes</label>
<input type="radio" id="Yes" name="UG/PG" value="Yes" onclick="text(0)" checked required>
<label for="No">No</label>
<input type="radio" id="No" name="UG/PG" value="No" onclick="text(1)">
</div>
<br>
<div id="Option1">
<label for="Current Semester">Current Semester:</label>
<input type="text" id="Current Semester" name="Current Semester" max="8">
</div>
<br>
<div id="Option2">
<label for="Year Of Passing">Year Of Passing:</label>
<input type="tel" id="Year Of Passing" name="Year Of Passing" required>
</div>
<br>
<label for="Course name">Course Name:</label>
<input type="text" id="Course Name" name="Course Name" required><br>
<br>
<label for="Branch name">Branch Name:</label>
<input type="text" id="Branch Name" name="Branch Name" required><br>
<br>
<label for="College">College:</label>
<input type="text" id="College" name="College" required><br>
<br>
<label for="Location Of College">Location Of College:</label>
<input type="text" id="Location Of College" name="Location Of College" required><br>
<br>
<div>
<label for="Internship Technology">Choose Technology For Internship:</label>
<select id="Internship Technology" name="Internship Technology" required>
<option selected value=" ">Select</option>
<option value="Python">Python</option>
<option value="Java Core">Java Core</option>
<option value="PowerBI">PowerBI</option>
<option value="AWS Cloud">AWS Cloud</option>
</select>
</div>
<br>
<div>
Your known Technologies:<br>
<input type="checkbox" id="React" name="React" value="React">
<label for="React">React</label>
<input type="checkbox" id="C++" name="C++" value="C++">
<label for="C++">C++</label>
<input type="checkbox" id="Java" name="Java" value="Java">
<label for="Java">Java</label>
<input type="checkbox" id="MySQL" name="MySQL" value="MySQL">
<label for="MySQL">MySQL</label><br>
<input type="checkbox" id="Other" name="Other" value="Other">
<label for="Other">Other</label> <input type="text" placeholder="Please Specify" id="Other" name="Other" disabled>
</div>
<br>
<div>
Referral (If any):
<label for="Yes">Yes</label>
<input type="radio" id="Yes" name="Referral" value="Yes" onclick="ext(0)" checked required>
<label for="No">No</label>
<input type="radio" id="No" name="Referral" value="No" onclick="ext(1)">
</div>
<br>
<div id="Style1">
<label for="Name Of Person">Name Of Person:</label>
<input type="text" id="Name Of Person" name="Name Of Person">
</div>
<br>
<label for="Duration Of Internship">Duration Of Internship (Months):</label>
<input type="number" id="Duration Of Internship" name="Duration Of Internship" max="4" min="2" required><br>
<br>
<label for="Start Date">Start Date:</label>
<input type="date" id="Start Date" name="Start Date" required>
<br>
<br>
<button type="submit">Register</button> <button type="reset">Reset</button>
<br>
<p><a href="index.html">Back to Home</a></p>

</form>
</div>
</body>
</html>