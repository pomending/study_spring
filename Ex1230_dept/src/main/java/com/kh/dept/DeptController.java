package com.kh.dept;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.DeptDAO;
import vo.DeptVO;

@Controller
public class DeptController {
	
	DeptDAO deptDAO;
	
	public DeptController( DeptDAO deptDAO ) {
		this.deptDAO = deptDAO;
	}
	
	@RequestMapping( value = { "/", "dept_list.do" })
	public String deptList(Model model) {
		model.addAttribute("list", deptDAO.selectList());
		return "dept_list";
	}
	
	@RequestMapping("/dept_del.do")
	public String deptDel(int deptno) {
		deptDAO.delete(deptno);
		return "redirect:dept_list.do";
	}
	
	@RequestMapping("/insert_form.do")
	public String insertForm() {
		return "insert_form";
	}
	
	@RequestMapping("/insert.do")
	public String insert( DeptVO vo ) {
		deptDAO.insert(vo);
		return "redirect:dept_list.do";
	}
	
	@RequestMapping("/update_form.do")
	public String updateForm( Model model, int deptno ) {
		model.addAttribute("vo", deptDAO.selectOne(deptno));
		return "update_form";
	}
	
	@RequestMapping("/update.do")
	public String update( DeptVO vo ) {
		deptDAO.update(vo);
		return "redirect:dept_list.do";
	}

}
