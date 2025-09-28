package com.zidio.service;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;


@Service
public class FileUploadService {
	
	@Autowired
	private Cloudinary cloudinary;
	
	public String uploadFile(MultipartFile file){
		
		try {
			Map<String,Object> uploadResult = cloudinary.uploader().upload(file.getBytes(),ObjectUtils.emptyMap());
			return uploadResult.get("secure_url").toString();
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Faild to upload files",e);
		}
		
	}
	
	 // Upload with folder/category
    public String uploadFile(MultipartFile file, String folder) {
        try {
            Map<String, Object> uploadResult = cloudinary.uploader()
                    .upload(file.getBytes(),
                            ObjectUtils.asMap("folder", folder));
            return uploadResult.get("secure_url").toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file to folder: " + folder, e);
        }
    }

}
