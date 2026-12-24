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
	public EnrollmentResult enrollment( EnrollmentVO vo, boolean allowWaiting ) {
		CourseVO course = courseDAO.courseOneForUpdate(vo.getCourseId());
		if( course == null ) {
			throw new EnrollmentException(EnrollmentResult.COURSE_NOT_FOUND);
		}
		if( course.getEnded() == 1 ) {
			throw new EnrollmentException(EnrollmentResult.COURSE_ENDED);
		}
		
		String status = enrollmentDAO.enrollmentStatus(vo);
		if( "ENROLLED".equals(status) ) {
			throw new EnrollmentException(EnrollmentResult.ALREADY_ENROLLED);
		}else if ( "WAITING".equals(status) ) {
			throw new EnrollmentException(EnrollmentResult.ALREADY_WAITING);
		}
		
		if( course.getMaxStudents() == course.getPresentStudents() ) {
			
			if( !allowWaiting ) {
				return EnrollmentResult.CHECK_WAITING;
			}
			
			enrollmentDAO.enrollmentInsertWaiting(vo); // 아직 없음
			return EnrollmentResult.WAITING_SUCCESS;
			
		}
		int res1 = courseDAO.courseRegi(vo.getCourseId());
		
		if( res1 == 0 ) {
			throw new EnrollmentException(EnrollmentResult.RETRY_REQUIRED);
		}
		enrollmentDAO.enrollmentInsert(vo);
		return EnrollmentResult.SUCCESS;
	}
	
	@Override
	public List<CourseVO> courseStudent(int studentId) {
		return courseDAO.courseStudent(studentId);
	}
	
	@Override
	@Transactional
	public EnrollmentResult cancelEnrollment(EnrollmentVO vo) {
		int res1 = courseDAO.courseCancel(vo.getCourseId());
		if( res1 == 0 ) {
			CourseVO course = courseDAO.courseOne(vo.getCourseId());
			if( course == null ) {
				throw new EnrollmentException(EnrollmentResult.COURSE_NOT_FOUND);
			}else if( course.getPresentStudents() == 0 ) {
				throw new EnrollmentException(EnrollmentResult.NOT_ENROLLED);
			}else if( course.getEnded() == 1 ) {
				throw new EnrollmentException(EnrollmentResult.COURSE_ENDED);
			}
			throw new EnrollmentException(EnrollmentResult.RETRY_REQUIRED);
		}else {
			int res2 = enrollmentDAO.enrollmentDelete(vo);
			if( res2 == 0 ) {
				throw new EnrollmentException(EnrollmentResult.NOT_ENROLLED);
			}
		}
		return EnrollmentResult.SUCCESS;
	}

}
