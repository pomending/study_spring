package com.kh.test_dept;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.DeptDAO;
import vo.DeptVO;

@Controller
public class DeptController {
	
	DeptDAO dept_dao;
	public DeptController( DeptDAO dept_dao ) {
		this.dept_dao = dept_dao;
	}
	
	@RequestMapping("/")
	public String selectDept(Model model) {
		
		List<DeptVO> list = dept_dao.selectList();
		model.addAttribute("list", list);
		
		return "dept_list";
		
	}

}
