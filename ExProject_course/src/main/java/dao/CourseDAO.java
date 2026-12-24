package dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import vo.CourseVO;

public class CourseDAO {
	
	SqlSession sqlSession;
	
	public CourseDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public List<CourseVO> courseList(){
		return sqlSession.selectList("c.course_list");
	}
	
	public CourseVO courseOne(int courseId) {
		return sqlSession.selectOne("c.course_one", courseId);
	}
	
	public CourseVO courseOneForUpdate(int courseId) {
		return sqlSession.selectOne("c.course_one_for_update", courseId);
	}
	
	public int courseRegi(int courseId) {
		return sqlSession.update("c.course_regi", courseId);
	}
	
	public int courseCancel(int courseId) {
		return sqlSession.update("c.course_cancel", courseId);
	}
	
	public List<CourseVO> courseStudent(int studentId) {
		return sqlSession.selectList("c.course_student", studentId);
	}

}
