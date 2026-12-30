package service;

import dto.LoginStudentDTO;

public interface AuthService {
	
	LoginStudentDTO login(String loginId, String password);

}
