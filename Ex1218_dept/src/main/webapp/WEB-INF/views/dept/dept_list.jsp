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
				if(!confirm("정말 삭제?")){
					return;
				}
				location.href='dept_del.do?deptno='+deptno;
			}
		</script>
	</head>
	
	<body>
		<input type="button" value="등록" onclick="location.href='dept_reg_form.do'" />
			
		<table border="1">
			<caption>부서목록</caption>
				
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
					<input type="button" value="수정" onclick="location.href='dept_upd_form.do?deptno=${vo.deptno}'" />
					<input type="button" value="삭제" onclick="del(${vo.deptno})" />
				</td>
			</tr>
			</c:forEach>
		</table>
	</body>
</html>