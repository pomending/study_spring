package service;

import vo.StudentVO;

public interface AuthService {
	
	StudentVO selectStudent(String loginId);

}
