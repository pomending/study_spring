<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script src="/course/resources/js/httpRequest.js"></script>
		<script>
			function login(f){
				
				let id = f.loginId.value;
				let pw = f.password.value;
				
				if( id === '' ){
					alert("ID를 입력하세요");
					return;
				}
				
				if( pw === '' ){
					alert("비번을 입력하세요");
					return;
				}
				
				sendRequest( "login.do", "loginId=" + encodeURIComponent(id) + "&password=" + encodeURIComponent(pw), resultLogin, "post" );
				
			}
			
			function resultLogin(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					let res = xhr.responseText;
					
					if( res === 'FAILED' ){
						alert('로그인 실패');
						return;
					}else if( res === 'SUCCESS' ){
						alert('로그인 성공');
						location.href="course_list.do";
					}else{
						alert('알 수 없음');
						return;
					}
					
				}
				
			}
		</script>
	</head>
	
	<body>
		<form>
			<table border="1">
				<caption>로그인</caption>
				<tr>
					<th>ID</th>
					<td>
						<input name="loginId" />
					</td>
				</tr>
				<tr>
					<th>비밀번호</th>
					<td>
						<input name="password" type="password" />
					</td>
				</tr>
				<tr>
					<td colspan="2">
						<input type="button" value="로그인" onclick="login(this.form)" />
						<input type="button" value="목록으로" onclick="location.href='course_list.do'" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>