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
			function send(f){
				
				if( f.studentId.value == '' ){
					alert('학생id를 입력하세요');
					return;
				}
				
				sendRequest("enrollment.do", 
						"studentId="+f.studentId.value+"&courseId="+f.courseId.value,
						resultEnrollment, "post");
				
			}
			
			function resultEnrollment(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					let result = xhr.responseText;
					if( result === 'SUCCESS' ){
						alert("등록 성공");
						location.href="course_list.do"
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
				<th>수강 신청</th>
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
					<form>
						<input name="studentId" placeholder="학생id" style="width:50px;"/>
						<input type="hidden" name="courseId" value="${ vo.courseId }" />
						<input type="button" value="수강신청" onclick="send(this.form)" />	
					</form>
				</td>
			</tr>
			</c:forEach>
		</table>
	</body>
</html>