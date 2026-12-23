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
		<c:if test="${ result eq 'already' }">${ nickname }은(는) 사용중</c:if>
		<c:if test="${ result eq 'none' }">${ nickname }은(는) 사용중 아님</c:if>
	</body>
</html>