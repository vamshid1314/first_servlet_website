<jsp:include page="include/header.jsp" />

<form action="${pageContext.request.contextPath}/site" method="post">
	UserName : <input type="text" name="userName" value = "${param.userName}" required="required" /><br />
	<br /> 
	Email: <input type="email" name="email" value = "${param.email}"  required="required" /><br /><br /> 
	<input type="hidden" name="form" value="updateUserOperation">
	<input type="hidden" name="user_id" value="${param.user_id}">
	<input type="submit" value="Update User">
</form>

<jsp:include page="include/footer.jsp" />

