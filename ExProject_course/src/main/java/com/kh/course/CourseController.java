package com.kh.course;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.CourseDAO;

@Controller
public class CourseController {

	CourseDAO courseDAO;
	
	public CourseController( CourseDAO courseDAO ) {
		this.courseDAO = courseDAO;
	}
	
	@RequestMapping(value = {"/", "/course_list.do"})
	public String courseList(Model model) {
		model.addAttribute("list", courseDAO.courseList());
		return "course/course_list";
	}
	
}
