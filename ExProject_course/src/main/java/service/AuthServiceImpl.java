package service;

import org.springframework.security.crypto.password.PasswordEncoder;

import dao.StudentDAO;
import dto.LoginStudentDTO;
import vo.StudentVO;

public class AuthServiceImpl implements AuthService{
	
	private final StudentDAO studentDAO;
	private final PasswordEncoder encoder;
	
	public AuthServiceImpl( StudentDAO studentDAO, PasswordEncoder encoder ) {
		this.studentDAO = studentDAO;
		this.encoder = encoder;
	}
	
	@Override
	public LoginStudentDTO login(String loginId, String password) {
		
		StudentVO vo = studentDAO.selectOne(loginId);
		
		if( vo != null && encoder.matches(password, vo.getPassword()) ) {
			return new LoginStudentDTO( 
					vo.getStudentId(), 
					vo.getStudentName(), 
					vo.getLoginId() );
		}
		
		return null;
		
	}

}
