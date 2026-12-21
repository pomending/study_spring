package dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import vo.MemberVO;

public class MemberDAO {
	
	SqlSession sqlSession;
	
	public MemberDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public List<MemberVO> memberList(){
		return sqlSession.selectList("m.member_list");
	}
	
	public MemberVO memberOne(int idx) {
		return sqlSession.selectOne("m.member_one", idx);
	}
	
	public int memberInsert(MemberVO vo) {
		return sqlSession.insert("m.member_insert", vo);
	}
	
	public int memberUpdate(MemberVO vo) {
		return sqlSession.update("m.member_update", vo);
	}
	
	public int memberDelete(int idx) {
		return sqlSession.delete("m.member_delete", idx);
	}

}
