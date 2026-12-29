package com.kh.file;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import vo.PhotoVO;

@Controller
public class FileuploadController {
	
	@Autowired
	ServletContext app;
	
	@RequestMapping(value= { "/", "/insert_form.do" })
	public String insert_form() {
		return "insert_form";
	}
	
	@RequestMapping("/upload.do")
	public String upload( Model model, PhotoVO vo ) throws IllegalStateException, IOException {
		
		String webPath = "/resources/upload/";
		String savePath = app.getRealPath(webPath);
		
		System.out.println("절대경로 : "+ savePath);
		
		//업로드를 시도한 파일의 정보
		MultipartFile photo = vo.getPhoto();
		
		String filename = "no";
		if( !photo.isEmpty() ) {
			//업로드된 파일이름 가져온다
			filename = photo.getOriginalFilename();
		}
		
		//저장할 파일의 경로 지정
		File saveFile = new File( savePath, filename );
		
		if( !saveFile.exists() ) {
			saveFile.mkdirs();
		}else {
			//중복되는 파일명 처리
			long time = System.currentTimeMillis();
			filename = String.format("%d_%s", time, filename);
			
			saveFile = new File( savePath, filename );
			
		}
		
		//내가 지정해준 saveFile경로로 photo가 가진 파일을 복사한다
		photo.transferTo(saveFile);
		
		vo.setFilename(filename);
		
		model.addAttribute("vo", vo);
		
		return "result";
		
	}

}
