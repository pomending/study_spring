package com.kh.course;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import dto.LoginStudentDTO;
import service.AuthService;

@Controller
public class AuthController {
	
	@Autowired
	HttpSession session;
	
	AuthService authService;
	
	public AuthController( AuthService authService ) {
		this.authService = authService;
	}
	
	@RequestMapping("/login_page.do")
	public String loginPage() {
		return "auth/login_page";
	}
	
	@RequestMapping(value = "/login.do", method = RequestMethod.POST)
	@ResponseBody
	public String login( String loginId, String password ) {
		
		LoginStudentDTO user = authService.login(loginId, password);
		
		if( user == null ) {
			return "FAILED";
		}else {
			session.setAttribute("user", user);
			return "SUCCESS";
		}
		
	}
	
	@RequestMapping("/logout.do")
	public String logout() {
		session.removeAttribute("user");
		return "redirect:course_list.do";
	}

}
