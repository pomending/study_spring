<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
		<script>
		
			window.onload = function(){
				document.getElementById("search").value = "${ param.search }";
				document.getElementById("search_text").value = "${ param.search_text }";
			}
		
			function search(){
				
				let search = document.getElementById("search").value;
				let search_text = document.getElementById("search_text").value;
				
				if( search != 'all' && search_text == '' ){
					alert('검색어를 입력하세요');
					return;
				}
				
				location.href='list.do?search='+search+'&search_text='+ encodeURIComponent( search_text )+"&page=1";
				
			}
		</script>
	</head>
	
	<body>
		<table border="1" width="700" align="center">
			<caption>:::게시판:::</caption>
			<tr>
				<th width="7%">번호</th>
				<th>제목</th>
				<th width="10%">작성자</th>
				<th width="15%">작성일</th>
				<th width="10%">조회수</th>
			</tr>
			<c:forEach var="vo" items="${ list }">
			<tr>
				<td align="center">
					${ vo.idx }
				</td>
				<td>
					<c:if test="${ vo.depth gt 0 }">
					<c:forEach begin="1" end="${ vo.depth }">
						&nbsp;
					</c:forEach>
						ㄴ
					</c:if>
					<c:if test="${ vo.del_info ne -1 }">
						<!-- 삭제가 안된 일반 게시글 -->
						<a href="view.do?idx=${ vo.idx }&page=${ empty param.page ? 1 : param.page }&search=${param.search}&search_text=${param.search_text}">
							${ vo.subject }
						</a>
					</c:if>
					<!-- 삭제된 게시글일때 -->
					<c:if test="${ vo.del_info eq -1 }">
						<font color="gray">삭제된 게시글 입니다</font>
					</c:if>
				</td>
				<td align="center">${ vo.name }</td>
				<td align="center">
					${ fn:split( vo.regdate, ' ' )[0] }
				</td>
				<td align="center">${ vo.readhit }</td>
			</tr>
			</c:forEach>
			<tr>
				<td colspan="5" align="right">
					<select id="search">
						<option value="all">전체보기</option>
						<option value="subject">제목</option>
						<option value="name">이름</option>
						<option value="content">내용</option>
						<option value="name_subject_content">이름+제목+내용</option>
					</select>
					<input id="search_text" />
					<input type="button" value="검색" onclick="search()"  style="margin:0 120px 0 0;" />
					<input type="button" value="글쓰기" onclick="location.href='insert_form.do'"/>			
				</td>
			</tr>
			<tr>
				<td colspan="5" align="center">
					${ pageMenu }
				</td>
			</tr>
		</table>
	</body>
</html>