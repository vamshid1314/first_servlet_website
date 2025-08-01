<jsp:include page="include/header.jsp" />

<form action="${pageContext.request.contextPath}/site" method="post">
	UserName : <input type="text" name="userName" required="required" /><br />
	<br /> Email: <input type="email" name="email" required="required" /><br />
	<br /> <input type="hidden" name="form" value="addUserOperation">
	<input type="submit" value="Add User">
</form>

<jsp:include page="include/footer.jsp" />

