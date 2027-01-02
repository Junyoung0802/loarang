package com.kh.loarang.file;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LocalFileService implements FileService{
	
	private final Path fileLocation;
	
	public LocalFileService() {
		this.fileLocation = Paths.get("uploads").toAbsolutePath().normalize();
	}
	
	@Override
	public String store(MultipartFile file) {
		
		String originalFileName = file.getOriginalFilename();
		
		
		
		return null;
	}

}
