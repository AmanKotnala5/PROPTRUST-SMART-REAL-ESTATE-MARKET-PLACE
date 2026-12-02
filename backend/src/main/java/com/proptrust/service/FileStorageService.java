package com.proptrust.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path rootPath;
    private final Path propertyImagesPath;
    private final Path documentsPath;

    public FileStorageService(@Value("${app.upload.dir:../uploads}") String uploadDir) {
        this.rootPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        this.propertyImagesPath = this.rootPath.resolve("properties");
        this.documentsPath = this.rootPath.resolve("documents");

        try {
            Files.createDirectories(this.propertyImagesPath);
            Files.createDirectories(this.documentsPath);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize upload directories", e);
        }
    }

    public String storePropertyImage(MultipartFile file) {
        return storeFile(file, propertyImagesPath, "/uploads/properties/");
    }

    public String storeDocument(MultipartFile file) {
        return storeFile(file, documentsPath, "/uploads/documents/");
    }

    private String storeFile(MultipartFile file, Path targetDir, String urlPrefix) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Cannot store empty file");
        }

        String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        String extension = "";
        int dotIdx = originalFilename.lastIndexOf('.');
        if (dotIdx >= 0) {
            extension = originalFilename.substring(dotIdx);
        }

        String storedFilename = UUID.randomUUID().toString() + extension;
        Path targetLocation = targetDir.resolve(storedFilename);

        try {
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
            return urlPrefix + storedFilename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file " + originalFilename, e);
        }
    }
}
