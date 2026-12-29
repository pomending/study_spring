package vo;

import org.springframework.web.multipart.MultipartFile;

public class PhotoVO {
	
	private String title, filename;
	//업로드 된 파일의 정보를 저장할 객체
	private MultipartFile photo;
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public MultipartFile getPhoto() {
		return photo;
	}
	public void setPhoto(MultipartFile photo) {
		this.photo = photo;
	}

}
