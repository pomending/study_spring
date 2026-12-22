<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<link rel="stylesheet" href="/visit/resources/css/visit.css" />
		<script src="/visit/resources/js/httpRequest.js"></script>
		<script>
			function del(f){
				
				if(!confirm("정말 삭제?")){
					return;
				}
				
				if(f.pwd.value !== f.c_pwd.value){
					alert("비번");
					return;
				}
				
				sendRequest("delete.do", "idx=" + f.idx.value, resultFn, "post");
				
			}
			
			function resultFn(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					if( xhr.responseText === 'yes' ){
						alert("삭제 성공");
						location.href="list.do?page=${ page }";
					}else{
						alert("삭제 실패");
					}
					
				}
				
			}
			
			function modify(f){
				
				if(f.pwd.value !== f.c_pwd.value){
					alert("비번");
					return;
				}
				
				f.action = "modify_form.do";
				f.method = "post";
				f.submit();
				
			}
		</script>
	</head>
	
	<body>
		<div id="main_box">
			<h1>:::방명록:::</h1>
			
			<div align="center">
				<input type="button" value="글쓰기" onclick="location.href='insert_form.do?page=${ empty param.page ? 1 : param.page }'" />
			</div>
			
			<c:forEach var="vo" items="${ list }">
			<div class="visit_box">
				<div class="type_content">${ vo.content }</div>
				<div class="type_name">
					${ vo.name }(${ vo.ip })
				</div>
				<div class="type_regdate">
					작성일 : ${ vo.regdate }
				</div>
			</div>
			
			<div>
				<form>
					<input type="hidden" name="page" value="${ empty param.page ? 1 : param.page }" />
					<input type="hidden" name="idx" value="${ vo.idx }" />
					<input type="hidden" name="pwd" value="${ vo.pwd }" />
					비밀번호 <input type="password" name="c_pwd" />
					<input type="button" value="수정" onclick="modify(this.form)" />
					<input type="button" value="삭제" onclick="del(this.form)" />
				</form>
			</div>
			
			</c:forEach>
			<div align="center">
			${ pageMenu }
			</div>
		</div>
	</body>
</html>