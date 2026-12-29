<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				
				f.action = "upload.do";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form method="post" enctype="multipart/form-data">
		
			<input name="title" placeholder="제목" /> <br/>
			
			<input type="file" name="photo" /> <br/>
			
			<input type="button" value="전송" onclick="send(this.form)" /> <br/>
		
		</form>
	</body>
</html>