package com.kh.course;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import service.AuthService;

@Controller
public class AuthController {
	
	AuthService authService;
	
	public AuthController( AuthService authService ) {
		this.authService = authService;
	}
	
	@RequestMapping("/login_page.do")
	public String loginPage() {
		return "auth/login_page";
	}
	
	@RequestMapping("/login.do")
	@ResponseBody
	public String login( String loginId, String password ) {
		
		
		
		return "";
		
	}

}
