<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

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
				
				f.action = "modify.do";
				f.method = "post";
				f.submit();
				
			}
			
			function deleteImg(f){
				
				let image_div = document.getElementById("image_div");
				
				f.ori_filename.value = "no_file";
				
				image_div.style.display = 'none';
				
			}
			
		</script>
	</head>
	
	<body>
		<form method="post" enctype="multipart/form-data">
			<input type="hidden" name="idx" value="${ vo.idx }" />
			<input type="hidden" name="ori_filename" value="${ vo.filename }" />
			<input type="hidden" name="del_filename" value="${ vo.filename }" />
			<input type="hidden" name="page" value="${ empty param.page ? 1 : param.page  }" />
			<h2>:::글 수정:::</h2>
			<div>
				<textarea name="content" rows="5" cols="70" style="resize:none;" wrap="on">${ vo.content }</textarea>
			</div>
			작성자 : <input name="name" value="${ vo.name }" />
			비밀번호 : <input type="password" name="pwd" />
			<div>
				<p>이미지</p>
				<c:if test="${ vo.filename ne 'no_file' }">
					<div id="image_div">
						<img src="/visit/resources/upload/${ vo.filename }" width="200" />
						<input type="button" value="X" onclick="deleteImg(this.form)" />
					</div>
				</c:if>
				<input type="file" name="photo" />
			</div>
			<div>
				<input type="button" value="수정" onclick="send(this.form)"/>
				<input type="button" value="목록으로" onclick="location.href='list.do'" />
			</div>
		</form>
	</body>
</html>