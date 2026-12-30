<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script src="/mail/resources/js/httpRequest.js"></script>
		<script>
			function mailCheck(f){
				sendRequest("mailCheck.do", "email=" + f.userEmail.value, resultMail, "post" );
				
			}
			
			function resultMail(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					alert("인증코드가 전송되었습니다");
					
				}
				
			}
		</script>
	</head>
	
	<body>
		<form>
			<input name="userEmail" placeholder="input email address" />
			
			<input type="button" value="본인인증" onclick="mailCheck(this.form)" />
			
			<br/>
			
			<input name="check_input" placeholder="인증번호 6자리" type="number"
					maxlength="6" disabled="disabled" />
			
			<input type="button" value="인증번호 확인" onclick="change_input(this.form)" />
			
			<div id="mail_check_div"></div>
		</form>
	</body>
</html>