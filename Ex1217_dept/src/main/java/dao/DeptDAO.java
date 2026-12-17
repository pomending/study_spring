package dao;

import java.util.ArrayList;
import java.util.List;

import vo.DeptVO;

public class DeptDAO {
	
	//부서목록
	public List<DeptVO> selectList(){
		
		List<DeptVO> list = new ArrayList<DeptVO>();
		
		DeptVO v1 = new DeptVO();
		v1.setDeptno(10);
		v1.setDname("관리부");
		v1.setLoc("101");
		
		DeptVO v2 = new DeptVO();
		v2.setDeptno(20);
		v2.setDname("총무부");
		v2.setLoc("202");
		
		list.add(v1);
		list.add(v2);
		
		return list;
		
	}

}
