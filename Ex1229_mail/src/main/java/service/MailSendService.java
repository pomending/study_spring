package service;

import java.util.Random;

import javax.mail.internet.MimeMessage;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

public class MailSendService {
	
	private JavaMailSender javaMailSender;
	private int authNumber = 0;
	
	public MailSendService( JavaMailSender javaMailSender ) {
		this.javaMailSender = javaMailSender;
	}
	
	//난수로 인증번호 생성
	public void makeRandomNumber() {
		Random rnd = new Random();
		
		//난수범위 111111 ~ 999999
		int checkNum = rnd.nextInt(888889) + 111111;
		System.out.println("인증번호 : " + checkNum);
		
		authNumber = checkNum;
	}
	
	//이메일 양식
	public String joinEmail( String email ) {
		
		makeRandomNumber();
		
		String setFrom = System.getenv("NAVER_MAIL_ID") + "@naver.com";
		
		//수신자의 메일주소
		String toMail = email;
		
		//이메일 제목
		String title = "회원가입 인증 요청";
		
		//이메일 내용
		String content = "인증번호는 <b>" + authNumber + "</b> 입니다";
		
		//메일 전송
		try {
			
			MimeMessage mail = javaMailSender.createMimeMessage();
			
			MimeMessageHelper mailHelper = new MimeMessageHelper( mail, true, "UTF-8" );
			
			mailHelper.setFrom(setFrom);
			mailHelper.setTo(toMail);
			mailHelper.setSubject(title);
			mailHelper.setText(content, true); //true:<b>를 태그로 인식 - 생성자 파라미터 true랑 둘다 쓰면 됨
			
			javaMailSender.send(mail);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return String.valueOf(authNumber);
		
	}

}
