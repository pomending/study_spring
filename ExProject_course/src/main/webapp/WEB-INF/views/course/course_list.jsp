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
				
				if( ${ empty sessionScope.user } ){
					alert('로그인을 해야 합니다');
					return;
				}
				
				sendRequest("enrollment.do", 
						"studentId=${sessionScope.user.studentId}&courseId="+f.courseId.value,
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
			
			function find(){
				
				location.href='enrollment_student.do?studentId=${sessionScope.user.studentId}';
				
			}
		</script>
	</head>
	
	<body>
		<div style="width:600px;">
			<div align="right">
				<c:if test="${ not empty sessionScope.user }">
					<span>${ sessionScope.user.studentName }님 안녕하세요</span>
					<input type="button" value="로그아웃" onclick="location.href='logout.do'" />
					<input type="button" value="내 강의" onclick="find()" />
				</c:if>
				<c:if test="${ empty sessionScope.user }">
					<input type="button" value="로그인" onclick="location.href='login_page.do'" />
				</c:if>
			</div>
			<table border="1" align="center" width="600">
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
					<td align="center">
						<form>
							<input type="hidden" name="courseId" value="${ vo.courseId }" />
							<input type="button" value="수강신청" onclick="send(this.form)" />	
						</form>
					</td>
				</tr>
				</c:forEach>
			</table>
		</div>
	</body>
</html>