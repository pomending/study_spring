package dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import vo.UserVO;

public class UserDAO {
	
	SqlSession sqlSession;
	
	public UserDAO( SqlSession sqlSession ) {
		this.sqlSession = sqlSession;
	}
	
	public List<UserVO> selectList(){
		return sqlSession.selectList("u.user_list");
	}
	
	public UserVO selectOne(int idx) {
		return sqlSession.selectOne("u.user_one", idx);
	}
	
	public UserVO checkId(String id) {
		return sqlSession.selectOne("u.user_check_id", id);
	}
	
	public int checkNick(String nickname) {
		return sqlSession.selectOne("u.user_check_nick", nickname);
	}
	
	public int insert( UserVO vo ) {
		return sqlSession.insert("u.user_insert", vo);
	}

}
