<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				
				if(f.name.value === ''){
					alert('이름');
					return;
				}
				if(f.content.value === ''){
					alert('내용');
					return;
				}
				if(f.pwd.value === ''){
					alert('비번');
					return;
				}
				
				f.action = "insert.do";
				f.method = "post";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form method="post" enctype="multipart/form-data">
			<h2>:::새 글 작성:::</h2>
			<div>
				<textarea name="content" rows="5" cols="70" style="resize:none;" wrap="on"></textarea>
			</div>
			<div>
				<span>파일첨부 : </span>
				<input type="file" name="photo" />
			</div>
			작성자 : <input name="name" />
			비밀번호 : <input type="password" name="pwd" />
			<div>
				<input type="button" value="글쓰기" onclick="send(this.form)"/>
				<input type="button" value="목록으로" onclick="location.href='list.do?page=${ empty param.page ? 1 : param.page }'" />
			</div>
		</form>
	</body>
</html>