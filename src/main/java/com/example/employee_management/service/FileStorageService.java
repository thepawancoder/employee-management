package com.example.employee_management.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.employee_management.exception.FileStorageException;
import com.example.employee_management.exception.InvalidImageException;

@Service
public class FileStorageService {

    private final Path employeeUploadDir = Paths.get("uploads/employees");
    private final Path bankUploadDir = Paths.get("uploads/banks");

    public FileStorageService() {
        try {
            Files.createDirectories(employeeUploadDir);
            Files.createDirectories(bankUploadDir);
        } catch (IOException e) {
            throw new FileStorageException("Could not create upload directories", e);
        }
    }
    
    public Path getEmployeeUploadDir() {return employeeUploadDir;}
   
    
    public Path getBankUploadDir() {return bankUploadDir;}
    

    //  EMPLOYEE IMAGe
    public String saveEmployeeImage(MultipartFile file, String empCode) {
        validateImage(file);

        try {
            String extension = getFileExtension(file);
            String fileName = empCode + extension;

            Path filePath = employeeUploadDir.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return filePath.getFileName().toString();
        } catch (IOException e) {
            throw new FileStorageException("Failed to store employee image", e);
        }
    }

    //  BANK IMAGE 
    public String saveBankImage(
            MultipartFile file,
            String empCode,
            int bankIndex) {

        validateImage(file);

        try {
            String extension = getFileExtension(file);
            

            String fileName = empCode + "_BNK_" + bankIndex + extension;
            Path filePath = bankUploadDir.resolve(fileName);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return fileName;
        } catch (IOException e) {
            throw new FileStorageException("Failed to store bank image", e);
        }
    }

    // HELPERS 
    private void validateImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new InvalidImageException("Image file is empty");
        }

        String contentType = file.getContentType();
        if (!"image/jpeg".equals(contentType) &&
            !"image/png".equals(contentType)) {
            throw new InvalidImageException("Only JPG and PNG images are allowed");
        }
    }

    private String getFileExtension(MultipartFile file) {
        if ("image/png".equals(file.getContentType())) {
            return ".png";
        }
        return ".jpg";
    }
}
