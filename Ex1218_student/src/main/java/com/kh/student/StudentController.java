package com.kh.student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import dao.StudentDAO;
import vo.StudentVO;

@Controller
public class StudentController {
	
	StudentDAO studentDAO;
	
	public void setStudentDAO(StudentDAO studentDAO) {
		this.studentDAO = studentDAO;
	}
	
	@RequestMapping( value= {"/", "/student_list.do"} )
	public String studentList( Model model ) {
		model.addAttribute("list", studentDAO.selectList());
		return "student/student_list";
	}
	
	@RequestMapping("/student_insert_form.do")
	public String studentInsertForm() {
		return "student/student_insert_form";
	}
	
	@RequestMapping("/student_insert.do")
	public String studentInsert( StudentVO vo ) {
		studentDAO.insert(vo);
		return "redirect:student_list.do";
	}
	
	@RequestMapping("/student_del.do")
	@ResponseBody //return값을 콜백으로 돌려보내는 어노테이션
	public String studentDel( int no ) {
		return studentDAO.delete(no) == 1 ? "yes" : "no" ;
	}
	
	@RequestMapping("/student_update_form.do")
	public String studentUpdateForm( Model model, int no ) {
		model.addAttribute("vo", studentDAO.selectOne(no));
		return "student/student_update_form";
	}
	
	@RequestMapping("/student_update.do")
	public String studentUpdate( StudentVO vo ) {
		studentDAO.update(vo);
		return "redirect:student_list.do";
	}

}
