<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fnt" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script src="/course/resources/js/httpRequest.js"></script>
		<script>
		
			function cancelEnrollment(studentId, courseId){
				
				if(!confirm("정말로 취소하시겠습니까?")){
					return;
				}
				
				sendRequest("cancel_enrollment.do", "courseId=" + courseId, 
						resultFn, "post");
				
			}
			
			function resultFn(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					let result = xhr.responseText;
					if( result === 'LOGIN_REQUIRED' ){
						alert('로그인이 필요합니다');
						return;
					}else if( result === 'SUCCESS' ){
						alert('취소 성공');
						location.href='enrollment_student.do';
					}else{
						alert(result);
						return;
					}
					
				}
				
			}
		
		</script>
	</head>
	
	<body>
		<table border="1">
			<caption>강의목록</caption>
			<tr>
				<th>강의명</th>
				<th>강사</th>
				<th>시작일</th>
				<th>종료일</th>
				<th>수강 정원</th>
				<th>현재 인원</th>
				<th>수강 취소</th>
			</tr>
			<c:forEach var="vo" items="${ list }">
			<tr>
				<td>${ vo.courseName }</td>
				<td>${ vo.teacherName }</td>
				<td>
					${ fnt:split(vo.startDate, " ")[0] }
				</td>
				<td>
					${ fnt:split(vo.endDate, " ")[0] }
				</td>
				<td>${ vo.maxStudents }</td>
				<td>${ vo.presentStudents }</td>
				<td>
					<input type="button" value="수강취소" onclick="cancelEnrollment( ${ studentId }, ${ vo.courseId } )" />
				</td>
			</tr>
			</c:forEach>
			<tr>
				<td colspan="7" align="center">
					<input type="button" value="전체목록으로" onclick="location.href='course_list.do'"/>
				</td>
			</tr>
		</table>
	</body>
</html>