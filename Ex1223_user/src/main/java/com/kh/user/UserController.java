package com.kh.user;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import dao.UserDAO;
import vo.UserVO;

@Controller
public class UserController {
	
	@Autowired
	HttpSession session;
	
	UserDAO userDAO;
	
	public UserController( UserDAO userDAO ) {
		this.userDAO = userDAO;
	}
	
	@RequestMapping(value= {"/", "/user_list.do"})
	public String userList( Model model ) {
		model.addAttribute("list", userDAO.selectList());
		return "user/user_list";
	}
	
	@RequestMapping("/signup_form.do")
	public String signupForm() {
		return "user/signup_form";
	}
	
	@RequestMapping("/check_id.do")
	@ResponseBody
	public String checkId( String id ) {
		String res = userDAO.checkId(id) != null ? "no" : "yes";
		return String.format("[{'res':'%s', 'id':'%s'}]", res, id);
	}
	
	@RequestMapping("/signup.do")
	public String signup( UserVO vo ) {
		userDAO.insert(vo);
		return "redirect:user_list.do";
	}
	
	@RequestMapping("/check_nick.do")
	public String checkNick( Model model, String nickname ) {
		String result = "";
		if( nickname != null && !nickname.isEmpty()) {
			result = userDAO.checkNick(nickname) != 0 ? "already" : "none";
		}
		model.addAttribute("nickname", nickname);
		model.addAttribute("result", result);
		return "user/nickname";
		
	}
	
	@RequestMapping("/login_form.do")
	public String loginForm() {
		return "user/login_form";
	}
	
	@RequestMapping("/login.do")
	@ResponseBody
	public String login( UserVO vo ) {
		String resStr = "";
		UserVO loginVO = userDAO.checkId(vo.getId());
		if( loginVO == null ) {
			resStr = "no_id";
		}else if( !vo.getPwd().equals(loginVO.getPwd()) ) {
			resStr = "wrong_pwd";
		}else {
			resStr = "yes";
			session.setAttribute("user", loginVO);
		}
		return resStr;
	}
	
	@RequestMapping("/logout.do")
	public String logout() {
		session.removeAttribute("user");
		return "redirect:user_list.do";
	}

}
