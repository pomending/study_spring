package com.kh.student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import dao.MemberDAO;
import vo.MemberVO;

@Controller
public class MemController {
	
	MemberDAO memberDAO;
	
	public MemController( MemberDAO memberDAO ) {
		this.memberDAO = memberDAO;
	}
	
	@RequestMapping(value = {"/", "/member_list.do"})
	public String memberList(Model model) {
		model.addAttribute("list", memberDAO.memberList());
		return "member/member_list";
	}
	
	@RequestMapping("/member_insert_form.do")
	public String memberInsertForm() {
		return "member/member_insert_form";
	}
	
	@RequestMapping("/member_insert.do")
	public String memberInsert(MemberVO vo) {
		memberDAO.memberInsert(vo);
		return "redirect:member_list.do";
	}
	
	@RequestMapping("/member_delete.do")
	@ResponseBody
	public String memberDelete(int idx) {
		return memberDAO.memberDelete(idx) == 1 ? "yes" : "no";
	}
	
	@RequestMapping("/member_update_form.do")
	public String memberUpdateForm(Model model, int idx) {
		model.addAttribute("vo", memberDAO.memberOne(idx));
		return "member/member_update_form";
	}
	
	@RequestMapping("/member_update.do")
	public String memberUpdate(MemberVO vo) {
		memberDAO.memberUpdate(vo);
		return "redirect:member_list.do";
	}

}
