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
			function del(idx){
				if(!confirm("정말 삭제?")){
					return;
				}
				sendRequest("member_delete.do", "idx=" + idx, resultFn, "post");
			}
			
			function resultFn(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					if( xhr.responseText === 'yes' ){
						alert('삭제 성공');
					}else{
						alert('삭제 실패');
					}
					location.href='member_list.do';
					
				}
			}
		</script>
	</head>
	
	<body>
		<table border="1">
			<caption>회원목록</caption>
			<tr>
				<th>번호</th>
				<th>이름</th>
				<th>아이디</th>
				<th>비번</th>
				<th>이메일</th>
				<th>주소</th>
				<th>비고</th>
			</tr>
			<c:forEach var="vo" items="${ list }">
			<tr>
				<td>${ vo.idx }</td>
				<td>${ vo.name }</td>
				<td>${ vo.id }</td>
				<td>${ vo.pwd }</td>
				<td>${ vo.email }</td>
				<td>${ vo.addr }</td>
				<td>
					<input type="button" value="수정" onclick="location.href='member_update_form.do?idx=${ vo.idx }'" />
					<input type="button" value="삭제" onclick="del(${ vo.idx })" />
				</td>
			</tr>
			</c:forEach>
			<tr>
				<td colspan="7" align="center">
					<input type="button" value="등록" onclick="location.href='member_insert_form.do'" />
					<input type="button" value="학생 테이블 보기" onclick="location.href='student_list.do'" />
				</td>
			</tr>
		</table>
	</body>
</html>