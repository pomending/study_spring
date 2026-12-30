<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				
				let deptno = f.deptno.value;
				let dname = f.dname.value;
				let loc = f.loc.value;
				
				if(deptno === ''){
					alert('부서번호를 입력하세요');
					return;
				}
				if(dname === ''){
					alert('부서이름을 입력하세요');
					return;
				}
				if(loc === ''){
					alert('부서위치를 입력하세요');
					return;
				}
				
				location.href="update.do?deptno=" + deptno + "&dname=" + dname + "&loc=" + loc;
				
			}
		</script>
	</head>
	
	<body>
		<form>
			<table border="1">
				<caption>부서 수정</caption>
				<tr>
					<th>부서번호</th>
					<td>
						<input type="hidden" name="deptno" value="${ vo.deptno }" />
						${ vo.deptno }
					</td>
				</tr>
				<tr>
					<th>부서이름</th>
					<td>
						<input name="dname" value="${ vo.dname }" />
					</td>
				</tr>
				<tr>
					<th>부서위치</th>
					<td>
						<input name="loc" value="${ vo.loc }" />
					</td>
				</tr>
				<tr>
					<td colspan="2">
						<input type="button" value="수정" onclick="send(this.form)" />
						<input type="button" value="목록으로" onclick="location.href='dept_list.do'" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>