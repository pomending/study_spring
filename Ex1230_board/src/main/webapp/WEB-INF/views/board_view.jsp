<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script src="/board/resources/js/httpRequest.js"></script>
		<script>
			function modify(f){
				
				if( f.pwd.value !== f.ori_pwd.value ){
					alert('비밀번호를 확인하세요');
					return;
				}
				
				f.action = "update_form.do?idx="+f.idx.value+"&page="+${ param.page };
				f.submit();
				
			}
			
			function del(f){
				
				if(!confirm("삭제 하시겠습니까?")){
					return;
				}
				
				if( f.pwd.value === '' ){
					alert('비밀번호를 입력하세요');
					return;
				}
				
				let url = "del.do";
				let param = "idx=" + f.idx.value + "&pwd=" + encodeURIComponent(f.pwd.value);
				
				sendRequest( url, param, resultFn, "post" );
				
			}
			
			function resultFn(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					let data = xhr.responseText;
					
					if( data === 'no' ){
						alert('비밀번호를 확인하세요');
					}
					
					if( data === 'yes' ){
						alert('게시글이 삭제되었습니다');
						location.href = 'list.do?page=' + ${ param.page };
					}
					
				}
				
			}
		</script>
	</head>
	
	<body>
		<table border="1" width="700" align="center">
			<caption>글 보기</caption>
			<tr>
				<th width="10%">제목</th>
				<td width="60%">${ vo.subject }</td>
				<th width="10%">조회수</th>
				<td>${ vo.readhit }</td>
			</tr>
			<tr>
				<th>작성자</th>
				<td>${ vo.name }</td>
				<th>IP</th>
				<td>${ vo.ip }</td>
			</tr>
			<tr>
				<th>작성일</th>
				<td colspan="3">${ vo.regdate }</td>
			</tr>
			<tr>
				<th colspan="4">내용</th>
			</tr>
			<tr>
				<td colspan="4">
					<textarea style="border:none; resize:none; width:680px; min-height:180px;">${ vo.content }</textarea>
				</td>
			</tr>
			<tr>
				<td colspan="4">
					<form>
						<c:if test="${ vo.depth eq 0 }">
							<input type="button" value="답글" onclick="location.href='reply_form.do?idx=${ vo.idx }&page=${ param.page }&search=${param.search}&search_text=${param.search_text}'"/>
						</c:if>
						<input type="button" value="목록으로" onclick="location.href='list.do?page=${ param.page }&search=${param.search}&search_text=${param.search_text}'" />
						<input type="hidden" name="idx" value="${ vo.idx }" />
						<input type="hidden" name="page" value="${ param.page }" />
						<input type="hidden" name="ori_pwd" value="${ vo.pwd }" />
						<input type="button" value="삭제" onclick="del(this.form)" />
						<input type="button" value="수정" onclick="modify(this.form)" />
						<input type="password" name="pwd" />
					</form>
				</td>
			</tr>
		</table>
	</body>
</html>