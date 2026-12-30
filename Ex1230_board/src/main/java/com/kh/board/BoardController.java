package com.kh.board;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import common.Common;
import common.Paging;
import dao.BoardDAO;
import vo.BoardVO;

@Controller
public class BoardController {
	
	@Autowired
	HttpServletRequest request;
	
	@Autowired
	HttpSession session;
	
	BoardDAO boardDAO;
	
	public void setBoardDAO(BoardDAO boardDAO) {
		this.boardDAO = boardDAO;
	}
	
	@RequestMapping(value = { "/", "/list.do" })
	public String list( Model model, String page, String search, String search_text ) {
		
		//list.do?page=2
		//list.do?
		//list.do?page=
		int nowPage = 1;
		if( page != null && !page.isEmpty() ) {
			nowPage = Integer.parseInt(page);
		}
		
		//한 페이지에 표시될 게시글의 시작과 끝 번호
		int start = ( nowPage - 1 ) * Common.Board.BLOCKLIST + 1;
		int end = start + Common.Board.BLOCKLIST - 1;
		
		//start와 end를 맵에 저장
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("start", start);
		map.put("end", end);
		
		//검색관련 내용
		if( search != null && !search.equals("all") ) {
			
			//검색어가 입력된 경우
			switch( search ) {
			case "name_subject_content":
				map.put("name", search_text);
				map.put("subject", search_text);
				map.put("content", search_text);
				break;
			case "name":
				map.put("name", search_text);
				break;
			case "subject":
				map.put("subject", search_text);
				break;
			case "content":
				map.put("content", search_text);
				break;
			}
			
		}
		
		//목록 가져오기
		List<BoardVO> list = boardDAO.selectList(map);
		
		//전체게시글 수
		int row_total = boardDAO.rowTotal(map);
		
		//검색어를 포함하는 페이지 메뉴 생성 준비
		String search_param = String.format("search=%s&search_text=%s", search, search_text);
		
		//페이지 메뉴 생성
		String pageMenu = Paging.getPaging("list.do", 
											nowPage, 
											row_total,
											search_param,
											Common.Board.BLOCKLIST,
											Common.Board.BLOCKPAGE);
		
		session.removeAttribute("rh");
		
		model.addAttribute("list", list);
		model.addAttribute("pageMenu", pageMenu);
		
		return "board_list";
		
	}
	
	@RequestMapping("/view.do")
	public String view( Model model, int idx ) {
		
		BoardVO vo = boardDAO.selectOne(idx);
		
		//삭제된 글인지 확인
		if( vo.getDel_info() == -1 ) {
			return "del_error_page";
		}
		
		//조회수 증가
		if( (String)session.getAttribute("rh") == null ) {
			boardDAO.updReadhit(idx);
			session.setAttribute("rh", "yes");
		}
		
		model.addAttribute("vo", vo);
		
		return "board_view";
		
	}
	
	@RequestMapping("/insert_form.do")
	public String insertForm() {
		return "board_write_form";
	}
	
	@RequestMapping("/insert.do")
	public String insert( BoardVO vo ) {
		
		vo.setIp(request.getRemoteAddr());
		
		boardDAO.insert(vo);
		
		return "redirect:list.do";
		
	}
	
	@RequestMapping("/del.do")
	@ResponseBody
	public String del( int idx, String pwd ) {
		
		BoardVO baseVO = boardDAO.selectOne(idx);
		
		if( !baseVO.getPwd().equals(pwd) ) {
			return "no";
		}
		
		//게시글 삭제(된 것 처럼 업데이트)
		int res = boardDAO.delUpd(idx);
		
		if( res == 1 ) {
			return "yes";
		}
		
		return "";
		
	}
	
	@RequestMapping("/update_form.do")
	public String updateForm( Model model, int idx, String page ) {
		
		BoardVO vo = boardDAO.selectOne(idx);
		
		model.addAttribute("vo", vo);
		model.addAttribute("page", page);
		return "board_update_form";
		
	}
	
	@RequestMapping("/update.do")
	public String update( String page, BoardVO vo ) {
		
		int nowPage = 1;
		if( page != null && !page.isEmpty() ) {
			nowPage = Integer.parseInt(page);
		}
		
		vo.setIp(request.getRemoteAddr());
		
		boardDAO.update(vo);
		
		return "redirect:list.do?page=" + nowPage;
		
	}
	
	@RequestMapping("/reply_form.do")
	public String replyForm( int idx, String page, String search, String search_text ) {
		return "board_reply_form";
	}
	
	@RequestMapping("/reply.do")
	public String reply( int idx, String search, String page, String search_text, BoardVO vo ) throws UnsupportedEncodingException {
		
		int nowPage = 1;
		if( page != null && !page.isEmpty() ) {
			nowPage = Integer.parseInt(page);
		}
		
		//댓글을 달고 싶은(기준글) 게시글 정보
		BoardVO baseVO = boardDAO.selectOne(idx);
		
		//기준글의 step보다 큰 값을 +1 한다
		boardDAO.updStep(baseVO);
		
		vo.setIp(request.getRemoteAddr());
		vo.setRef(baseVO.getRef());
		vo.setStep(baseVO.getStep() + 1);
		vo.setDepth(baseVO.getDepth() + 1);
		
		boardDAO.reply(vo);
		
		return "redirect:list.do?page=" + nowPage + "&search=" + search + "&search_text=" + URLEncoder.encode(search_text, "utf-8");
		
	}

}
