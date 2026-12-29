package com.kh.course;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import service.EnrollmentException;
import service.EnrollmentService;
import vo.EnrollmentVO;

@Controller
public class EnrollmentController {
	
	private final EnrollmentService enrollmentService;
	
	public EnrollmentController( EnrollmentService enrollmentService ) {
		this.enrollmentService = enrollmentService;
	}
	
	@RequestMapping("/enrollment.do")
	@ResponseBody
	public String enrollment( EnrollmentVO vo, 
			@RequestParam( value="allowWaiting", defaultValue="false")
			boolean allowWaiting ) {
		try {
			return enrollmentService.enrollment(vo, allowWaiting).name();
		} catch (EnrollmentException e) {
			return e.getResult().name();
		}
	}
	
	@RequestMapping("/enrollment_student.do")
	public String enrollmentStudent(Model model, int studentId) {
		model.addAttribute("list", enrollmentService.courseStudent(studentId));
		model.addAttribute("studentId", studentId);
		return "enrollment/enrollment_list";
	}
	
	@RequestMapping("/cancel_enrollment.do")
	@ResponseBody
	public String cancelEnrollment( EnrollmentVO vo ) {
		try {
			return enrollmentService.cancelEnrollment(vo).name();
		} catch (EnrollmentException e) {
			return e.getResult().name();
		}
	}

}
