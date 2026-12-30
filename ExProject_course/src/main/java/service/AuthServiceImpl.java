package service;

import dao.StudentDAO;
import vo.StudentVO;

public class AuthServiceImpl implements AuthService{
	
	StudentDAO studentDAO;
	
	public AuthServiceImpl( StudentDAO studentDAO ) {
		this.studentDAO = studentDAO;
	}
	
	@Override
	public StudentVO selectStudent(String loginId) {
		return studentDAO.selectOne(loginId);
	}

}
