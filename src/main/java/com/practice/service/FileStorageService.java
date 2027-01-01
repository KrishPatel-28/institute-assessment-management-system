package com.practice.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.practice.exception.ValidationException;

public interface FileStorageService {

    String storeFile(MultipartFile file) throws IOException, ValidationException;

    void delete(String fileName);
}
