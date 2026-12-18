package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.MemberDAO;

@Controller
public class MemberController {

	MemberDAO member_dao;
	public MemberController(MemberDAO member_dao) {
		this.member_dao = member_dao;
	}
	
	@RequestMapping( "member_list.do" )
	public String memberList(Model model) {
		model.addAttribute("list", member_dao.selectList());
		return "member_list";
	}
	
}
