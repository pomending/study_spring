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
		
			function checkPwd(f, callback){
				
				let c_pwd = f.c_pwd.value;
				let idx = f.idx.value;
				
				if( c_pwd === '' ){
					alert("비번을 입력");
					return;
				}
				
				sendRequest("pwd_chk.do", "idx=" + idx + "&pwd=" + encodeURIComponent(c_pwd) , 
						
					function(){
					
						if( xhr.readyState === 4 && xhr.status === 200 ){
							
							let data = eval(xhr.responseText);
							
							if( data[0].res === 'no' ){
								alert('비밀번호 틀렸음');
								return;
							}
							
							if( data[0].res === 'yes' ){
								callback(idx);
							}
							
						}
					
					}, 
					
				"post");
				
			}
			
			function del(idx){
				
				if(!confirm("정말 삭제?")){
					return;
				}
				
				sendRequest('delete.do', 'idx=' + idx, resultDel, "post");
				
			}
			
			function resultDel(){
				
				if( xhr.readyState === 4 && xhr.status === 200 ){
					
					if( xhr.responseText === 'yes' ){
						alert('삭제 성공');
						location.href='list.do?page=${page}';
					}else{
						alert('삭제 실패');
					}
					
				}
				
			}
			
			function modify(idx){
				location.href = 'modify_form.do?idx='+idx+'&page=${page}';
			}
		</script>
	</head>
	
	<body>
		<div id="main_box">
			<h1>:::방명록:::</h1>
			
			<div align="center">
				<input type="button" value="글쓰기" onclick="location.href='insert_form.do?page=${ page }'" />
			</div>
			
			<c:forEach var="vo" items="${ list }">
			<div class="visit_box">
				<div class="type_content">${ vo.content }
					<c:if test="${ vo.filename ne 'no_file' }">
						<img src="/visit/resources/upload/${ vo.filename }" width="200" />
					</c:if>
				</div>
				
				<div class="type_name">
					${ vo.name }(${ vo.ip })
				</div>
				
				<div class="type_regdate">
					작성일 : ${ vo.regdate }
				</div>
			</div>
			
			<div>
				<form>
					<input type="hidden" name="idx" value="${ vo.idx }" />
					비밀번호 <input type="password" name="c_pwd" />
					<input type="button" value="수정" onclick="checkPwd(this.form, modify)" />
					<input type="button" value="삭제" onclick="checkPwd(this.form, del)" />
				</form>
			</div>
			
			</c:forEach>
			<div align="center">
			${ pageMenu }
			</div>
		</div>
	</body>
</html>