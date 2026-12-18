<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title><script>
			function send(f){
				
				f.action = "student_update.do";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form>
			<input type="hidden" name="no" value="${ vo.no }" />
			<table border="1">
				<caption>학생수정</caption>
				<tr>
					<th>이름</th>
					<td>
						<input name="name" value="${ vo.name }" />
					</td>
				</tr>
				<tr>
					<th>국어</th>
					<td>
						<input name="kor" value="${ vo.kor }" />
					</td>
				</tr>
				<tr>
					<th>영어</th>
					<td>
						<input name="eng" value="${ vo.eng }" />
					</td>
				</tr>
				<tr>
					<th>수학</th>
					<td>
						<input name="mat" value="${ vo.mat }" />
					</td>
				</tr>
				<tr>
					<td>
						<input type="button" value="수정" onclick="send(this.form)" />
						<input type="button" value="목록으로" onclick="location.href='student_list.do'" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>