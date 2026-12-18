package com.kh.dept;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.DeptDAO;
import vo.DeptVO;

@Controller
public class DeptController {
	
	DeptDAO deptDAO;
	
	public void setDeptDAO(DeptDAO deptDAO) {
		this.deptDAO = deptDAO;
	}
	
	@RequestMapping( value= {"/", "/dept_list.do"} )
	public String deptList( Model model ) {
		model.addAttribute("list", deptDAO.selectList());
		return "dept/dept_list";
	}
	
	//부서등록폼으로 이동
	@RequestMapping("/dept_reg_form.do")
	public String regForm() {
		return "dept/dept_reg_form";
	}
	
	@RequestMapping("/dept_reg.do")
	public String deptReg( DeptVO vo ) {
		
		int res = deptDAO.insert(vo);
		return "redirect:dept_list.do";
		
	}
	
	@RequestMapping("/dept_del.do")
	public String deptDel( int deptno ) {
		
		deptDAO.delete(deptno);
		return "redirect:dept_list.do";
		
	}
	
	@RequestMapping("/dept_upd_form.do")
	public String deptUpdForm( Model model, int deptno ) {
		model.addAttribute("vo",deptDAO.selectOne(deptno));
		return "dept/dept_upd_form";
	}
	
	@RequestMapping("/dept_update.do")
	public String deptUpdate(DeptVO vo) {
		
		deptDAO.update(vo);
		return "redirect:dept_list.do";
		
	}
	
}
