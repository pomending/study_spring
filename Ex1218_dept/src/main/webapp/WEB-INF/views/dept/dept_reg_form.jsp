<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				
				if(f.deptno.value === ''){
					alert('부서번호');
					f.deptno.focus();
					return;
				}
				
				f.action = "dept_reg.do";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form>
			<table border="1">
				<caption>:::부서등록:::</caption>
				<tr>
					<th>부서번호</th>
					<td>
						<input name="deptno" />
					</td>
				</tr>
				<tr>
					<th>부서이름</th>
					<td>
						<input name="dname" />
					</td>
				</tr>
				<tr>
					<th>부서위치</th>
					<td>
						<input name="loc" />
					</td>
				</tr>
				<tr>
					<td colspan="2" align="center">
						<input type="button" value="등록" onclick="send(this.form)" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>