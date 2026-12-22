package com.kh.visit;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import dao.VisitDAO;
import vo.VisitVO;

@Controller
public class VisitController {
	
	VisitDAO visitDAO;

	public VisitController( VisitDAO visitDAO ) {
		this.visitDAO = visitDAO;
	}
	
	@RequestMapping(value = {"/", "/list.do"})
	public String list(Model model) {
		model.addAttribute("list", visitDAO.selectList());
		return "visit/visit_list";
	}
	
	@RequestMapping("/insert_form.do")
	public String insertForm() {
		return "visit/visit_insert_form";
	}
	
	@RequestMapping("/insert.do")
	public String insert( VisitVO vo, HttpServletRequest request ) {
		vo.setIp(request.getRemoteAddr());
		visitDAO.visitInsert(vo);
		return "redirect:list.do";
	}
	
	@RequestMapping("/delete.do")
	@ResponseBody
	public String delete( int idx ) {
		return visitDAO.visitDelete(idx) == 1 ? "yes" : "no";
	}

}
