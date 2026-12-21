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

}
