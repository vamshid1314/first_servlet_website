<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<%
if (request.getAttribute("title") == null) {
	out.print("<title>HomePage</title>");
} else {
	out.print("<title>" + request.getAttribute("title") + "</title>");
}
%>
<style>
body {
	font-family: Arial, sans-serif;
	margin: 0;
	padding: 0;
}

header {
	background-color: #2c3e50;
	color: white;
	padding: 15px 20px;
}

nav a {
	color: white;
	margin-right: 15px;
	text-decoration: none;
}
</style>
</head>
<body>
	<header>
		<h2>Home</h2>
		<nav>
			<a href="<%=request.getContextPath()%>/home?page=home">Home</a> 
			<a href="<%=request.getContextPath()%>/site?page=listUsers">List Users</a>
			<a href="<%=request.getContextPath()%>/site?page=addUsers">Add User</a>
		</nav>
	</header>
	<main style="padding: 20px;"></main>
</body>
</html>
