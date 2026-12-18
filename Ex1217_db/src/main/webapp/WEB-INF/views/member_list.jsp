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
		<table border="1">
			<caption>회원목록</caption>
			<tr>
				<th>번호</th>
				<th>이름</th>
				<th>id</th>
				<th>비번</th>
				<th>주소</th>
			</tr>
			<c:forEach var="vo" items="${ list }">
			<tr>
				<td>${ vo.idx }</td>
				<td>${ vo.name }</td>
				<td>${ vo.id }</td>
				<td>${ vo.pwd }</td>
				<td>${ vo.addr }</td>
			</tr>
			</c:forEach>
		</table>
	</body>
</html>