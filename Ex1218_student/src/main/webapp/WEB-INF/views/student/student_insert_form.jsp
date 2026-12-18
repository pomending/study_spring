<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				
				f.action = "student_insert.do";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form>
			<table border="1">
				<caption>학생등록</caption>
				<tr>
					<th>이름</th>
					<td>
						<input name="name" />
					</td>
				</tr>
				<tr>
					<th>국어</th>
					<td>
						<input name="kor" />
					</td>
				</tr>
				<tr>
					<th>영어</th>
					<td>
						<input name="eng" />
					</td>
				</tr>
				<tr>
					<th>수학</th>
					<td>
						<input name="mat" />
					</td>
				</tr>
				<tr>
					<td>
						<input type="button" value="등록" onclick="send(this.form)" />
						<input type="button" value="목록으로" onclick="location.href='student_list.do'" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>