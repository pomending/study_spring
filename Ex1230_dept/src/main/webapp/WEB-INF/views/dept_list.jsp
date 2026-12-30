<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function del(deptno){
				
				if(!confirm("정말로 삭제하시겠습니까?")){
					return;
				}
				
				location.href='dept_del.do?deptno=' + deptno;
				
			}
		</script>
	</head>
	
	<body>
		<table border="1">
			<caption>부서 목록</caption>
			<tr>
				<th>부서번호</th>
				<th>부서이름</th>
				<th>부서위치</th>
				<th>비고</th>
			</tr>
			<c:forEach var="vo" items="${ list }">
			<tr>
				<td>${ vo.deptno }</td>
				<td>${ vo.dname }</td>
				<td>${ vo.loc }</td>
				<td>
					<input type="button" value="수정" onclick="location.href='update_form.do?deptno=${vo.deptno}'" />
					<input type="button" value="삭제" onclick="del(${vo.deptno})" />
				</td>
			</tr>
			</c:forEach>
			<tr>
				<td colspan="4" align="center">
					<input type="button" value="부서등록" onclick="location.href='insert_form.do'" />
				</td>
			</tr>
		</table>
	</body>
</html>