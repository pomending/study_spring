package dao;

import org.apache.ibatis.session.SqlSession;

import vo.StudentVO;

public class StudentDAO {
	
	SqlSession sqlSession;
	
	public StudentDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public StudentVO selectOne(String loginId) {
		return sqlSession.selectOne("s.student_one", loginId);
	}

}
