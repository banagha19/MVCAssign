<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>register page</title>
</head>
<body>
	<%
	Object obj = request.getAttribute("error");

	if (obj != null) {
		String error = (String) obj;
		out.println(error);
	}
	%>
	
<h3>Registration Page</h3>
<form action="register" method="post">
    Username : <input name="username"><br>
    Password : <input name="password" type="password"><br>
    Email : <input name="email"><br><br>
    <input type="submit" name="Register">
</form>
</body>
</html>