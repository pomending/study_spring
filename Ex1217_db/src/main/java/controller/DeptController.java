package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.DeptDAO;

@Controller
public class DeptController {
	
	DeptDAO dept_dao;
	
	public DeptController( DeptDAO dept_dao ) {
		this.dept_dao = dept_dao;
	}
	
	@RequestMapping( value={"/", "/list.do"} )
	public String deptList( Model model ) {
		
		model.addAttribute( "list", dept_dao.selectList() );
		return "dept_list";
		
	}

}
