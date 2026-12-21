package service;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import dao.CourseDAO;
import dao.EnrollmentDAO;
import vo.CourseVO;
import vo.EnrollmentVO;

public class EnrollmentServiceImpl implements EnrollmentService {
	
	EnrollmentDAO enrollmentDAO;
	CourseDAO courseDAO;
	
	public EnrollmentServiceImpl( 
			EnrollmentDAO enrollmentDAO, CourseDAO courseDAO ) {
		this.enrollmentDAO = enrollmentDAO;
		this.courseDAO = courseDAO;
	}
	
	@Override
	@Transactional
	public EnrollmentResult enrollment( EnrollmentVO vo ) {
		int res1 = courseDAO.courseRegi(vo.getCourseId());
		if( res1 == 0 ) {
			CourseVO course = courseDAO.courseOne(vo.getCourseId());
			if( course == null ) {
				return EnrollmentResult.COURSE_NOT_FOUND;
			}else if( course.getMaxStudents() == course.getPresentStudents() ) {
				return EnrollmentResult.COURSE_FULL;
			}else if( course.getEnded() == 1 ) {
				return EnrollmentResult.COURSE_ENDED;
			}
		}else {
			enrollmentDAO.enrollmentInsert(vo);
		}
		return EnrollmentResult.SUCCESS;
	}

}
