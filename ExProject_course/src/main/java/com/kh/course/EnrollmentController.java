package com.kh.course;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import service.EnrollmentResult;
import service.EnrollmentService;
import vo.EnrollmentVO;

@Controller
public class EnrollmentController {
	
	EnrollmentService enrollmentService;
	
	public EnrollmentController( EnrollmentService enrollmentService ) {
		this.enrollmentService = enrollmentService;
	}
	
	@RequestMapping("/enrollment.do")
	@ResponseBody
	public EnrollmentResult enrollment( EnrollmentVO vo ) {
		return enrollmentService.enrollment(vo);
	}

}
