package com.kh.mail;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import service.MailSendService;

@Controller
public class EmailController {
	
	MailSendService mss;
	
	public EmailController( MailSendService mss ) {
		this.mss = mss;
	}
	
	@RequestMapping( value = {"/", "/start.do"} )
	public String start() {
		return "mail_sender";
	}
	
	@RequestMapping("/mailCheck.do")
	@ResponseBody
	public String mailCheck( String email ) {
		return mss.joinEmail(email);
	}
	
	@RequestMapping("/main_content.do")
	public String main_content() {
		return "main_content";
	}

}
