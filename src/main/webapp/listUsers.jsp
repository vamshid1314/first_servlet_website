<%@ page import="java.util.List"%>
<%@ page import="test.entity.User"%>

<jsp:include page="include/header.jsp" />


<h1>List Users</h1>

<table border="1">
	<thead>
		<tr>
			<th>User Id</th>
			<th>User Name</th>
			<th>Email</th>
			<th>Operation(s)</th>
		</tr>
	</thead>

	<tbody>
		<%
		List<User> listusers = (List<User>) request.getAttribute("listusers");
		for (User _user : listusers) {
			out.print("<tr>");
			out.print("<td>" + _user.getUser_id() + "</td>");
			out.print("<td>" + _user.getUserName() + "</td>");
			out.print("<td>" + _user.getEmail() + "</td>");
			
			String userName = _user.getUserName() != null ? _user.getUserName() : "";
			String email = _user.getEmail() != null ? _user.getEmail() : "";
			String encodedName = java.net.URLEncoder.encode(userName, "UTF-8");
			String encodedEmail = java.net.URLEncoder.encode(email, "UTF-8");
			out.print(
				"<td><a href="+request.getContextPath()+"/site?page=updateUsers&user_id="+_user.getUser_id()+"&userName="+encodedName+"&email="+encodedEmail+">Update</a>");
			out.print(" | ");
			out.print(
					"<a href="+request.getContextPath()+"/site?page=deleteUsers&user_id="+_user.getUser_id()+">Delete</a></td>");
			out.print("</tr>");
		}
		%>
	</tbody>

</table>

<jsp:include page="include/footer.jsp" />

