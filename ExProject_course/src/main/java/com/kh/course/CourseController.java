package com.kh.course;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.CourseDAO;

@Controller
public class CourseController {
	
	@Autowired
	HttpSession session;

	CourseDAO courseDAO;
	
	public CourseController( CourseDAO courseDAO ) {
		this.courseDAO = courseDAO;
	}
	
	@RequestMapping(value = {"/", "/course_list.do"})
	public String courseList( Model model ) {
		model.addAttribute("list", courseDAO.courseList());
		return "course/course_list";
	}
	
}
