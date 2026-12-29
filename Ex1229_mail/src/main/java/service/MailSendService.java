package service;

import org.springframework.mail.javamail.JavaMailSender;

public class MailSendService {
	
	private JavaMailSender javaMailSender;
	private int authNumber = 0;
	
	public MailSendService( JavaMailSender javaMailSender ) {
		this.javaMailSender = javaMailSender;
	}

}
