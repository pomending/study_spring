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
			
			f.action="update.do";
			f.method="post";
			f.submit();
			
		}
		</script>
	</head>
	
	<body>
		<form>
			<input type="hidden" name="idx" value="${ vo.idx }" />
			<input type="hidden" name="page" value="${ page }" />
			<table border="1" width="700" align="center">
				<caption>:::게시글 수정:::</caption>
				<tr>
					<th width="10%">제목</th>
					<td>
						<input name="subject" value="${ vo.subject }"/>
					</td>
				</tr>
				<tr>
					<th>작성자</th>
					<td>
						<input name="name" value="${ vo.name }" />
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
						<textarea name="content" cols="100" rows="10" style="resize:none;" >${ vo.content }</textarea>
					</td>
				</tr>
				<tr>
					<td colspan="2" align="right">
						<input type="button" value="수정" onclick="send(this.form)" />
						<input type="button" value="취소" onclick="history.go(-1)" />
					</td>
				</tr>
			</table>
		</form>
	</body>
</html>