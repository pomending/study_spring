package dao;

import org.apache.ibatis.session.SqlSession;

import vo.EnrollmentVO;

public class EnrollmentDAO {
	
	SqlSession sqlSession;
	
	public EnrollmentDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public String enrollmentStatus( EnrollmentVO vo ) {
		return sqlSession.selectOne("e.enrollment_status", vo);
	}
	
	public int enrollmentInsert( EnrollmentVO vo ) {
		return sqlSession.insert("e.enrollment_insert", vo);
	}
	
	public int enrollmentInsertWaiting( EnrollmentVO vo ) {
		return sqlSession.insert("e.enrollment_insert_waiting", vo);
	}
	
	public int enrollmentDelete( EnrollmentVO vo ) {
		return sqlSession.delete("e.enrollment_delete", vo);
	}

}
