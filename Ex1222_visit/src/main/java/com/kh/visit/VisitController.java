package com.kh.visit;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import dao.VisitDAO;
import util.Common;
import util.Paging;
import vo.VisitVO;

@Controller
public class VisitController {
	
	//자동연결 : 개발자가 직접 bean으로 등록하지 않아도
	//프레임워크 내에서 자동으로 메모리를 할당해주도록 하는 설정
	@Autowired
	HttpServletRequest request;
	
	@Autowired
	HttpSession session;
	
	@Autowired
	ServletContext app;
	
	VisitDAO visitDAO;
	PasswordEncoder encoder;
	
	public VisitController( VisitDAO visitDAO, PasswordEncoder encoder ) {
		this.visitDAO = visitDAO;
		this.encoder = encoder;
	}
	
	@RequestMapping(value = {"/", "/list.do"})
	public String list(Model model, String page) {
		
		int nowPage = page != null && !page.isEmpty() ? 
				Integer.parseInt(page) : 1;
		
		int row_total = visitDAO.rowTotal();
		
		int start = ( nowPage - 1 ) * Common.Visit.BLOCKLIST + 1;
		int end = start + Common.Visit.BLOCKLIST - 1;
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("start", start);
		map.put("end", end);
		
		String pageMenu = Paging.getPaging("list.do", 
											nowPage, 
											row_total, 
											Common.Visit.BLOCKLIST, 
											Common.Visit.BLOCKPAGE );
		
		model.addAttribute("page", nowPage);
		model.addAttribute("pageMenu", pageMenu);
		model.addAttribute("list", visitDAO.selectList(map));
		
		return "visit/visit_list";
	}
	
	@RequestMapping("/insert_form.do")
	public String insertForm() {
		return "visit/visit_insert_form";
	}
	
	@RequestMapping("/insert.do")
	public String insert( VisitVO vo ) throws IllegalStateException, IOException {
		vo.setIp(request.getRemoteAddr());
		vo.setPwd(encoder.encode(vo.getPwd()));
		
		String webPath = "/resources/upload/";
		String savePath = app.getRealPath(webPath);
		
		System.out.println("절대경로 : " + savePath);
		
		//업로드 된 파일의 정보
		MultipartFile photo = vo.getPhoto();
		String filename = "no_file";
		
		if( !photo.isEmpty() ) {
			filename = photo.getOriginalFilename();
			File saveFile = new File(savePath, filename);
			if( !saveFile.exists() ) {
				saveFile.mkdirs();
			}else {
				//동일한 파일이 있을때 이름변경
				long time = System.currentTimeMillis();
				filename = String.format("%d_%s", time, filename);
				saveFile = new File(savePath, filename);
			}
			
			photo.transferTo(saveFile);
			
		}
		
		vo.setFilename(filename);
		
		visitDAO.visitInsert(vo);
		return "redirect:list.do";
	}
	
	@RequestMapping("/delete.do")
	@ResponseBody
	public String delete( int idx ) {
		VisitVO vo = visitDAO.selectOne(idx);
		return visitDAO.visitDelete(idx) == 1 ? "yes" : "no";
	}
	
	@RequestMapping("/pwd_chk.do")
	@ResponseBody
	public String pwdChk( VisitVO vo ) {
		VisitVO visit = visitDAO.selectOne(vo.getIdx());
		String res = encoder.matches( vo.getPwd(), visit.getPwd() ) ? "yes" : "no";
		return String.format("[{'res':'%s', 'idx':'%d'}]", res, visit.getIdx() );
	}
	
	@RequestMapping("/modify_form.do")
	public String modifyForm( Model model, int idx ) {
		model.addAttribute("vo", visitDAO.selectOne(idx));
		return "visit/visit_modify_form";
	}
	
	@RequestMapping("/modify.do")
	public String modify( VisitVO vo, String page ) {
		vo.setIp(request.getRemoteAddr());
		vo.setPwd(encoder.encode(vo.getPwd()));
		visitDAO.visitUpdate(vo);
		return "redirect:list.do?page=" + page;
	}
	
}
