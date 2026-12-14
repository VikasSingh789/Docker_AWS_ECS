package com.docker.machine.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.docker.machine.service.AWSS3Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/s3")
@Slf4j
public class AWSS3Controller {
	
	private final AWSS3Service awsS3Service;

	@PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public String uploadPDF(@RequestParam("file") MultipartFile file) throws Exception {
		log.info("In AWSS3Controller::uploadPDF()");
		return awsS3Service.uploadPDF(file);
	}
}
