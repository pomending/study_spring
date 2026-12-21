package service;

import org.springframework.web.bind.annotation.RequestMapping;

import dao.CourseDAO;
import dao.EnrollmentDAO;
import vo.EnrollmentVO;

public class EnrollmentService {
	
	EnrollmentDAO enrollmentDAO;
	CourseDAO courseDAO;
	
	public void setCourseDAO(CourseDAO courseDAO) {
		this.courseDAO = courseDAO;
	}
	public void setEnrollmentDAO(EnrollmentDAO enrollmentDAO) {
		this.enrollmentDAO = enrollmentDAO;
	}
	
	@RequestMapping("/enrollment.do")
	public String enrollment( EnrollmentVO vo ) {
		int res = courseDAO.courseRegi(vo.getCourseId());
		if( res == 1 ) {
			enrollmentDAO.enrollmentInsert(vo);
		}
		return "course/course_list";
	}

}
