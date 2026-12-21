<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				
				if(f.id.value === ''){
					alert('아이디');
					return;
				}
				if(f.pwd.value === ''){
					alert('비번');
					return;
				}// 나머지는 생략
				
				f.action = "member_update.do";
				f.method = "post";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form>
		<input type="hidden" name="idx" value="${ vo.idx }" />
			<table border="1">
				<caption>회원등록</caption>
				<tr>
					<th>이름</th>
					<td>
						<input name="name" value="${ vo.name }" />
					</td>
				</tr>
				<tr>
					<th>아이디</th>
					<td>
						<input name="id" value="${ vo.id }" />
					</td>
				</tr>
				<tr>
					<th>비번</th>
					<td>
						<input name="pwd" type="password" />
					</td>
				</tr>
				<tr>
					<th>이메일</th>
					<td>
						<input name="email" value="${ vo.email }" />
					</td>
				</tr>
				<tr>
					<th>주소</th>
					<td>
						<input name="addr" value="${ vo.addr }" />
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