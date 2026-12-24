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
				<td colspan="5" align="right">
					<c:if test="${ not empty sessionScope.user }">
						${ sessionScope.user.nickname }님 하이
						<input type="button" value="로그아웃" onclick="location.href='logout.do'" />
					</c:if>
					<c:if test="${ empty sessionScope.user }">
						<input type="button" value="로그인" onclick="location.href='login_form.do'" />
					</c:if>
					<input type="button" value="회원가입" onclick="location.href='signup_form.do'" />
				</td>
			</tr>
			<tr>
				<th>번호</th>
				<th>이름</th>
				<th>닉네임</th>
				<th>아이디</th>
				<th>비밀번호</th>
			</tr>
			<c:forEach var="vo" items="${ list }">
			<tr>
				<td>${ vo.idx }</td>
				<td>${ vo.name }</td>
				<td>
				<c:if test="${ sessionScope.user.idx ne vo.idx }">
					${ vo.nickname }
				</c:if>
				<c:if test="${ sessionScope.user.idx eq vo.idx }">
					<a href="user_view.do?idx=${ vo.idx }">${ vo.nickname }</a>
				</c:if>
				</td>
				<td>${ vo.id }</td>
				<td>${ vo.pwd }</td>
			</tr>
			</c:forEach>
		</table>
	</body>
</html>