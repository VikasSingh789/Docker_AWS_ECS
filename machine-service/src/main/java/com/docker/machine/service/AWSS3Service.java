package com.docker.machine.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
@RequiredArgsConstructor
@Slf4j
public class AWSS3Service {

	private final S3Client s3Client;
	
	@Value("${aws.s3.bucket-name}")
	private String bucketName;

	public String uploadPDF(MultipartFile file) throws Exception {
		log.info("In AWSS3Service::uploadPDF()");
		if (file.isEmpty() || !file.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
			throw new IllegalArgumentException("Please upload a PDF file");
		}
		String key = "documents/" + java.util.UUID.randomUUID() + ".pdf";
		PutObjectRequest request = PutObjectRequest.builder().bucket(bucketName).key(key).contentType("application/pdf").build();
		s3Client.putObject(request, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));
		return "PDF uploaded successfully. S3 Key: " + key;
	}
}
