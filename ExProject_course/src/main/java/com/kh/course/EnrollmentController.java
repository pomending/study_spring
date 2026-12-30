package com.kh.course;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import dto.LoginStudentDTO;
import service.EnrollmentException;
import service.EnrollmentService;
import vo.EnrollmentVO;

@Controller
public class EnrollmentController {
	
	@Autowired
	HttpSession session;
	
	private final EnrollmentService enrollmentService;
	
	public EnrollmentController( EnrollmentService enrollmentService ) {
		this.enrollmentService = enrollmentService;
	}
	
	@RequestMapping("/enrollment.do")
	@ResponseBody
	public String enrollment( EnrollmentVO vo ) {
		LoginStudentDTO user = (LoginStudentDTO)session.getAttribute("user");
		vo.setStudentId(user.getStudentId());
		try {
			return enrollmentService.enrollment(vo).name();
		} catch (EnrollmentException e) {
			return e.getResult().name();
		}
	}
	
	@RequestMapping("/enrollment_student.do")
	public String enrollmentStudent(Model model) {
		LoginStudentDTO user = (LoginStudentDTO)session.getAttribute("user");
		int studentId = user.getStudentId();
		model.addAttribute("list", enrollmentService.courseStudent(studentId));
		model.addAttribute("studentId", studentId);
		return "enrollment/enrollment_list";
	}
	
	@RequestMapping("/cancel_enrollment.do")
	@ResponseBody
	public String cancelEnrollment( EnrollmentVO vo ) {
		LoginStudentDTO user = (LoginStudentDTO)session.getAttribute("user");
		vo.setStudentId(user.getStudentId());
		try {
			return enrollmentService.cancelEnrollment(vo).name();
		} catch (EnrollmentException e) {
			return e.getResult().name();
		}
	}

}
