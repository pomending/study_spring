package dto;

public class LoginStudentDTO {
	
	private final int studentId;
	private final String studentName, loginId;
	
	public LoginStudentDTO(int studentId, String studentName, String loginId) {
		this.studentId = studentId;
		this.studentName = studentName;
		this.loginId = loginId;
	}

	public int getStudentId() {
		return studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public String getLoginId() {
		return loginId;
	}

}
