<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send1(f){
				
				f.action = "insert1.do";
				f.submit();
				
			}
			
			function send2(f){
				
				f.action = "insert2.do";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form>
		
			<table border="1">
				<caption>파라미터 전달</caption>
				
				<tr>
					<th>이름</th>
					<td>
						<input name="name" />
					</td>
				</tr>
				
				<tr>
					<th>나이</th>
					<td>
						<input name="age" />
					</td>
				</tr>
				
				<tr>
					<th>전화번호</th>
					<td>
						<input name="tel" />
					</td>
				</tr>
				
				<tr>
					<td colspan="2">
						<input type="button" value="전송1" onclick="send1(this.form)" />
						<input type="button" value="전송2" onclick="send2(this.form)" />
					</td>
				</tr>
			</table>
			
		</form>
	</body>
</html>