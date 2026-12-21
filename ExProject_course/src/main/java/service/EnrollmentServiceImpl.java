package service;

import java.util.List;

import org.springframework.dao.DuplicateKeyException;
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
				throw new EnrollmentException(EnrollmentResult.COURSE_NOT_FOUND);
			}else if( course.getMaxStudents() == course.getPresentStudents() ) {
				throw new EnrollmentException(EnrollmentResult.COURSE_FULL);
			}else if( course.getEnded() == 1 ) {
				throw new EnrollmentException(EnrollmentResult.COURSE_ENDED);
			}
		}else {
			try {
				enrollmentDAO.enrollmentInsert(vo);
			} catch (DuplicateKeyException e) {
				throw new EnrollmentException(EnrollmentResult.ALREADY_ENROLLED);
			}
		}
		return EnrollmentResult.SUCCESS;
	}
	
	@Override
	public List<CourseVO> courseStudent(int studentId) {
		return courseDAO.courseStudent(studentId);
	}

}
