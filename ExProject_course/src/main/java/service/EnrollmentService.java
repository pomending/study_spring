package service;

import java.util.List;

import vo.CourseVO;
import vo.EnrollmentVO;

public interface EnrollmentService {
	
	EnrollmentResult enrollment(EnrollmentVO vo, boolean allowWaiting);
	EnrollmentResult cancelEnrollment(EnrollmentVO vo);
	List<CourseVO> courseStudent(int studentId);

}
