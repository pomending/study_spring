<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<jsp:include page="../index/check_login.jsp" />

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	
	<body>
		<table border="1">
			<caption>상세보기</caption>
			<tr>
				<th>번호</th>
				<td>${ vo.idx }</td>
			</tr>
			<tr>
				<th>id</th>
				<td>${ vo.id }</td>
			</tr>
			<tr>
				<th>이름</th>
				<td>${ vo.name }</td>
			</tr>
			<tr>
				<th>닉네임</th>
				<td>${ vo.nickname }</td>
			</tr>
			<tr>
				<th>비밀번호</th>
				<td>${ vo.pwd }</td>
			</tr>
			<tr>
				<td colspan="2" align="center">
					<input type="button" value="로그아웃" onclick="location.href='logout.do'" />
					<input type="button" value="목록으로" onclick="location.href='user_list.do'" />
				</td>
			</tr>
		</table>
	</body>
</html>