package vo;

public class CourseVO {
	
	private int courseId, teacherId, maxStudents, presentStudents, ended;
	private String courseName, startDate, endDate, teacherName, status;
	private Integer waitingRank;
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Integer getWaitingRank() {
		return waitingRank;
	}
	public void setWaitingRank(Integer waitingRank) {
		this.waitingRank = waitingRank;
	}
	public int getEnded() {
		return ended;
	}
	public void setEnded(int ended) {
		this.ended = ended;
	}
	public String getTeacherName() {
		return teacherName;
	}
	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public int getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}
	public int getMaxStudents() {
		return maxStudents;
	}
	public void setMaxStudents(int maxStudents) {
		this.maxStudents = maxStudents;
	}
	public int getPresentStudents() {
		return presentStudents;
	}
	public void setPresentStudents(int presentStudents) {
		this.presentStudents = presentStudents;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

}
