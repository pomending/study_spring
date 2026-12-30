package dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import vo.BoardVO;

public class BoardDAO {
	
	SqlSession sqlSession;
	
	public void setSqlSession(SqlSession sqlSession) {
		this.sqlSession = sqlSession;
	}
	
	public List<BoardVO> selectList(Map<String, Object> map){
		return sqlSession.selectList("b.board_list", map);
	}
	
	//게시글 수 가져오기
	public int rowTotal( Map<String, Object> map ) {
		return sqlSession.selectOne("b.board_count", map);
	}
	
	public BoardVO selectOne(int idx) {
		return sqlSession.selectOne("b.board_one", idx);
	}
	
	public int insert(BoardVO vo) {
		return sqlSession.insert("b.board_insert", vo);
	}
	
	public int reply(BoardVO vo) {
		return sqlSession.insert("b.board_reply", vo);
	}
	
	public int updReadhit(int idx) {
		return sqlSession.update("b.board_upd_readhit", idx);
	}
	
	public int updStep(BoardVO baseVO) {
		return sqlSession.insert("b.board_upd_step", baseVO);
	}
	
	public int update(BoardVO vo) {
		return sqlSession.insert("b.board_update", vo);
	}
	
	public int delUpd(int idx) {
		return sqlSession.insert("b.board_del_upd", idx);
	}
	
}
