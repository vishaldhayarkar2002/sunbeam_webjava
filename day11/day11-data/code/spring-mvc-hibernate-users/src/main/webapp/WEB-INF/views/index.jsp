<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
</head>
<body>
	<h5>Welcome 2 Spring MVC !!!!!!</h5>
	<c:url var="url" value="/test/test1" />
	<%-- http://localhost:8080/ctx_path/test/test1 --%>
	<h5>
		<a href="${url}">Test Model And View </a>
	</h5>
	<c:url var="url" value="/test/test2" />
	<%-- http://localhost:8080/ctx_path/test/test2 --%>
	<h5>
		<a href="${url}">Test Model Map </a>
	</h5>
	
	<c:url var="url" value="/users/list" />
	<%-- http://localhost:8080/ctx_path/users/list --%>
	<h5>
		<a href="${url}">List All Available Users</a>
	</h5>

</body>
</html>