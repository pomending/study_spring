package util;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PwdSecurity {
	
	BCryptPasswordEncoder encoder;
	
	public PwdSecurity( BCryptPasswordEncoder encoder ) {
		this.encoder = encoder;
	}
	
	//암호화
	public String pwdEncoding( String pwd ) {
		return encoder.encode(pwd);
	}
	
	//복호화
	public boolean pwdDecoding( String currPwd, String oriPwd ) {
		
		//currPwd : 암호화가 안된 현재 비번
		//oriPwd : DB에 저장되어 있는 암호화 된 비번
		return BCrypt.checkpw(currPwd, oriPwd);
	
	}
	
}
