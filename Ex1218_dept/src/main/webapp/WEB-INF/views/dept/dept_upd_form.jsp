<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				f.action = "dept_update.do";
				f.submit();
			}
		</script>
	</head>
	
	<body>
		<form>
			<input type="hidden" name="deptno" value=${ vo.deptno } />
			<table border="1">
				<caption>:::부서수정:::</caption>
				<tr>
					<th>부서이름</th>
					<td>
						<input name="dname" value="${ vo.dname }"/>
					</td>
				</tr>
				<tr>
					<th>부서위치</th>
					<td>
						<input name="loc" value="${ vo.loc }" />
					</td>
				</tr>
				<tr>
					<td colspan="2" align="center">
						<input type="button" value="수정" onclick="send(this.form)" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>