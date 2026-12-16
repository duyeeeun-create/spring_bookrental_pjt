package com.office.library.book.admin.util;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {
	
	final private String CLASS_NAME = "[UploadFileService]";
	
	public String upload(MultipartFile file) {
		
		System.out.println(CLASS_NAME.concat("upload()"));
		
		boolean result = false;
		
		//File 저장
		String fileOriName = file.getOriginalFilename();   //abc.jpg
		String fileExtension = 	
				fileOriName.substring(fileOriName.lastIndexOf("."), fileOriName.length()); //.jpg
		
		String uploadDir = "C:\\library\\upload\\"; //스토리지 서버
		
		UUID uuid = UUID.randomUUID();   //absd-34342wa4-34asda
		String uniqueName =	uuid.toString().replaceAll("-", "");  //absd34342wa434asda
		
		// "C:\\library\\upload\\absd34342wa434asda.jpg"
		File saveFile = new File(uploadDir + uniqueName + fileExtension);
		
		//mkdirs -> 자식 폴더까지 mkdir -> 한단계만 만들어줌
		if (!saveFile.exists()) {
			saveFile.mkdirs();			
		}
		
		try {
			file.transferTo(saveFile);  //물리적인 파일 생성
			result = true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (result) {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD SUCCESS"));
			return uniqueName + fileExtension;
			
		} else {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD FAIL"));
			return null;
		}
		

	}
	
	
	
}
