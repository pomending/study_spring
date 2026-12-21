package service;

public class EnrollmentException extends RuntimeException {
	
	private final EnrollmentResult result;
	
	public EnrollmentException( EnrollmentResult result ) {
		super(result.name());
		this.result = result;
	}
	
	public EnrollmentResult getResult() {
		return result;
	}

}
