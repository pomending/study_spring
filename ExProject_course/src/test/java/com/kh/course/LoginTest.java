package com.kh.course;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class LoginTest {

	public static void main(String[] args) {
		
		PasswordEncoder encoder = new BCryptPasswordEncoder();

	    for (int i = 1; i <= 4; i++) {
	        System.out.println(encoder.encode("1111"));
	    }

	}

}
