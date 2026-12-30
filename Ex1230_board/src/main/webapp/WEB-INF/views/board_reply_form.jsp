<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
			function send(f){
				
				if( f.name.value === '' ){
					alert('작성자를 입력하세요');
					return;
				}
				if( f.subject.value === '' ){
					alert('제목을 입력하세요');
					return;
				}
				if( f.pwd.value === '' ){
					alert('비번을 입력하세요');
					return;
				}
				
				f.action="reply.do?page=${ param.page }&search=${param.search}&search_text=${param.search_text}";
				f.method="post";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<form>
		
			<input type="hidden" name="idx" value="${ param.idx }" />
			
			<table border="1" width="700" align="center">
				<caption>:::댓글 등록:::</caption>
				<tr>
					<th width="10%">제목</th>
					<td>
						<input name="subject" />
					</td>
				</tr>
				<tr>
					<th>작성자</th>
					<td>
						<input name="name" />
					</td>
				</tr>
				<tr>
					<th>비밀번호</th>
					<td>
						<input name="pwd" type="password" />
					</td>
				</tr>
				<tr>
					<th colspan="2">내용</th>
				</tr>
				<tr>
					<td colspan="2">
						<textarea name="content" cols="100" rows="10" style="resize:none;" ></textarea>
					</td>
				</tr>
				<tr>
					<td colspan="2" align="right">
						<input type="button" value="등록" onclick="send(this.form)" />
						<input type="button" value="취소" onclick="location.href='list.do'" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>