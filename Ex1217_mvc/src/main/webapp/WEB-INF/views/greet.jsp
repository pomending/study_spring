<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	
	<body>
		${ msg } <br>
		안녕하세요 <br>
		<c:forEach var="s" items="${ msg2 }">
		${ s } <br>
		</c:forEach>
	</body>
</html>