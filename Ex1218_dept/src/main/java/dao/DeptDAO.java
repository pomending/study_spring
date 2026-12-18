package dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import vo.DeptVO;

public class DeptDAO {
	
	SqlSession sqlSession;
	
	public DeptDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public List<DeptVO> selectList(){
		return sqlSession.selectList("d.dept_list");
	}
	
	public DeptVO selectOne(int deptno) {
		return sqlSession.selectOne("d.dept_one", deptno);
	}
	
	public int insert(DeptVO vo) {
		return sqlSession.insert("d.dept_insert", vo);
	}
	
	public int update(DeptVO vo) {
		return sqlSession.update("d.dept_update", vo);
	}
	
	public int delete(int deptno) {
		return sqlSession.delete("d.dept_delete", deptno);
	}

}
