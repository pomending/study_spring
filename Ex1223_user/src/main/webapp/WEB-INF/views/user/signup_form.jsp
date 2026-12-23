<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script src="/user/resources/js/httpRequest.js"></script>
		<script>
		
			let b_idCheck = false;
			
			window.onload = function(){
				document.getElementById("nick_disp").innerHTML = "닉네임을 입력하세요";
			}
			
			function idCheck(f){
				
				let id = f.id.value;
				
				if( id === '' ){
					alert('아이디 입력');
					return;
				}
				
				sendRequest("check_id.do", "id=" + id, resultFn, "post");
				
			}
			
			function resultFn(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					let data = eval( xhr.responseText );
					
					if( data[0].res === 'no' ){
						alert( data[0].id + '은(는) 이미 사용중');
						return;
					}else{
						alert( data[0].id + '은(는) 사용 가능');
						b_idCheck = true;
					}
					
				}
				
			}
			
			function reCheck(){
				b_idCheck = false;
			}
			
			function send(f){
				
				if( b_idCheck !== true ){
					alert("아이디 중복확인 필요");
					return;
				}
				if( f.name.value === '' ){
					alert('이름');
					return;
				}
				if( f.pwd.value === '' ){
					alert('비번');
					return;
				}
				
				f.action = "signup.do";
				f.method = "post";
				f.submit();
				
			}
			
			function nick_check(f){
				
				let nickname = f.nickname.value;
				
				if( nickname === '' ){
					document.getElementById("nick_disp").innerHTML = "닉네임을 입력하세요";
					return;
				}
				
				sendRequest( "check_nick.do", "nickname=" + f.nickname.value, resultNick, "post" );
				
			}
			
			function resultNick(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					document.getElementById("nick_disp").innerHTML = xhr.responseText;
					
				}
				
			}
		
		</script>
	</head>
	
	<body>
		<form>
			<table border="1">
				<caption>회원가입</caption>
				<tr>
					<th>아이디</th>
					<td>
						<input name="id" onInput="reCheck()"/>
						<input type="button" value="중복확인" onclick="idCheck(this.form)" />
					</td>
				</tr>
				<tr>
					<th>이름</th>
					<td>
						<input name="name" />
					</td>
				</tr>
				<tr>
					<th>닉네임</th>
					<td>
						<input name="nickname" onInput="nick_check(this.form)"/> <br>
						<div id="nick_disp"></div>
					</td>
				</tr>
				<tr>
					<th>비밀번호</th>
					<td>
						<input name="pwd" type="password" />
					</td>
				</tr>
				<tr>
					<td colspan="2" align="center">
						<input type="button" value="회원가입" onclick="send(this.form)"/>
						<input type="button" value="목록으로" onclick="location.href='user_list.do'" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>