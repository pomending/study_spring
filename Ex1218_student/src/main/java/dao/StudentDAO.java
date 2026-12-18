package dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import vo.StudentVO;

public class StudentDAO {
	
	SqlSession sqlSession;
	
	public StudentDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public List<StudentVO> selectList(){
		return sqlSession.selectList("s.student_list");
	}
	
	public StudentVO selectOne(int no) {
		return sqlSession.selectOne("s.student_one", no);
	}
	
	public int insert(StudentVO vo) {
		return sqlSession.insert("s.student_insert", vo);
	}
	
	public int update(StudentVO vo) {
		return sqlSession.update("s.student_update", vo);
	}
	
	public int delete(int no) {
		return sqlSession.delete("s.student_delete", no);
	}

}
