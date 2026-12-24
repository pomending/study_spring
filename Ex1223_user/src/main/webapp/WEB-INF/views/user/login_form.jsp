<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script src="/user/resources/js/httpRequest.js"></script>
		<script>
			function send(f){
				
				let id = f.id.value;
				let pwd = f.pwd.value;
				
				if( id === '' ){
					alert('아이디');
					return;
				}
				if( pwd === '' ){
					alert('비번');
					return;
				}
				
				sendRequest("login.do", "id="+id+"&pwd="+encodeURIComponent(pwd), resultLogin, "post");
				
			}
			
			function resultLogin(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					let data = eval(xhr.responseText);
					if( data[0].resStr === 'no_id' ){
						alert('아이디가 없어요');
						return;
					}else if( data[0].resStr === 'wrong_pwd' ){
						alert('비번이 틀렸어요');
						return;
					}else if( data[0].resStr === 'yes' ){
						alert('로그인 성공');
						location.href='user_view.do?idx='+data[0].idx;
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
					<th>id</th>
					<td>
						<input name="id" />
					</td>
				</tr>
				<tr>
					<th>비번</th>
					<td>
						<input name="pwd" type="password" />
					</td>
				</tr>
				<tr>
					<td colspan="2" align="center">
						<input type="button" value="로그인" onclick="send(this.form)"/>
						<input type="button" value="목록으로" onclick="location.href='user_list.do'"/>
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>