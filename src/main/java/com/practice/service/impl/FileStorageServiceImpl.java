package com.practice.service.impl;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.practice.exception.ValidationException;
import com.practice.service.FileStorageService;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FileStorageServiceImpl implements FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private Path root;

    /**
     * Resolve the upload directory once, to an absolute path, and fail at startup
     * (not on the first upload) when it can not be created.
     */
    @PostConstruct
    void init() throws IOException {
	root = Paths.get(uploadDir).toAbsolutePath().normalize();
	Files.createDirectories(root);
    }

    @Override
    public String storeFile(MultipartFile file) throws IOException, ValidationException {
	if (file == null || file.isEmpty()) {
	    throw new IOException("Cannot store an empty file");
	}

	int dotIndex = file.getOriginalFilename().lastIndexOf('.');
	String extension = file.getOriginalFilename().substring(dotIndex);

	if (!(extension.equalsIgnoreCase(".jpg") || extension.equalsIgnoreCase(".jpeg")
		|| extension.equalsIgnoreCase(".png"))) {
	    throw new ValidationException("uploaded file is not a jpg|jpeg|png file");
	}

	String fileName = file.getOriginalFilename().substring(0, dotIndex) + System.currentTimeMillis() + extension;

	Path target = root.resolve(fileName).normalize();
	if (!target.startsWith(root)) {
	    throw new IOException("Invalid target path");
	}

	try (InputStream in = file.getInputStream()) {
	    Files.copy(in, target);
	    log.debug("Stored file {}", fileName);
	}
	return fileName;
    }

    @Override
    public void delete(String fileName) {
	if (fileName == null) {
	    return;
	}
	try {
	    Path target = root.resolve(fileName).normalize();
	    if (target.startsWith(root) && Files.deleteIfExists(target)) {
	        log.info("Deleted stored file {}", fileName);
	    }
	} catch (IOException ex) {
	    log.warn("Could not delete stored file {}", fileName, ex);
	}
    }
}
