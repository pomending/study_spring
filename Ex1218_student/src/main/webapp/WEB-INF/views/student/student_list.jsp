<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script src="/student/resources/js/httpRequest.js"></script>
		<script>
			function del(no){
				
				if(!confirm("정말 삭제할래요?")){
					return;
				}
				
				sendRequest( "student_del.do", "no=" + no, resultDel, "get" );
				
			}
			
			function resultDel(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					let res = xhr.responseText;
					
					if( res === 'yes' ){
						alert('삭제 성공');
						location.href="student_list.do"
					}else{
						alert('삭제 실패');
						return;
					}
					
				}
				
			}
		</script>
	</head>
	
	<body>
		<table border="1">
			<caption>학생목록</caption>
			<tr>
				<th>번호</th>
				<th>이름</th>
				<th>국어</th>
				<th>영어</th>
				<th>수학</th>
				<th>비고</th>
			</tr>
			<c:forEach var="vo" items="${ list }">
			<tr>
				<td>${ vo.no }</td>
				<td>${ vo.name }</td>
				<td>${ vo.kor }</td>
				<td>${ vo.eng }</td>
				<td>${ vo.mat }</td>
				<td>
					<input type="button" value="수정" onclick="location.href='student_update_form.do?no=${ vo.no }'" />
					<input type="button" value="삭제" onclick="del('${ vo.no }')" />
				</td>
			</tr>
			</c:forEach>
			<tr>
				<td>
					<input type="button" value="등록" onclick="location.href='student_insert_form.do'" />
				</td>
			</tr>
		</table>
	</body>
</html>