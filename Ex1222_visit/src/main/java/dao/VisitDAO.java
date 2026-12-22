package dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import vo.VisitVO;

public class VisitDAO {
	
	SqlSession sqlSession;
	
	public VisitDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public int rowTotal() {
		return sqlSession.selectOne("v.row_total");
	}
	
	public List<VisitVO> selectList(Map<String, Integer> map){
		return sqlSession.selectList("v.visit_list", map);
	}
	
	public VisitVO selectOne(int idx) {
		return sqlSession.selectOne("v.visit_one", idx);
	}
	
	public int visitInsert(VisitVO vo) {
		return sqlSession.insert("v.visit_insert", vo);
	}
	
	public int visitUpdate(VisitVO vo) {
		return sqlSession.update("v.visit_update", vo);
	}
	
	public int visitDelete(int idx) {
		return sqlSession.delete("v.visit_delete", idx);
	}

}
