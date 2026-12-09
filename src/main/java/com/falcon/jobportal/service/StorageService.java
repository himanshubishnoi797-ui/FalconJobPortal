package com.falcon.jobportal.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class StorageService {

    private final Path imagesDir;
    private final Path resumeDir;

    public StorageService(@Value("${app.upload.dir:./uploads}") String uploadDir) throws IOException {
        Path root = Paths.get(uploadDir).toAbsolutePath().normalize();
        this.imagesDir = root.resolve("images");
        this.resumeDir = root.resolve("resume");
        Files.createDirectories(this.imagesDir);
        Files.createDirectories(this.resumeDir);
    }

    public String storeProfilePic(MultipartFile file) throws IOException {
        return storeFile(file, imagesDir);
    }

    public String storeResume(MultipartFile file) throws IOException {
        return storeFile(file, resumeDir);
    }

    private String storeFile(MultipartFile file, Path targetDir) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select a non-empty file to upload.");
        }
        String original = StringUtils.cleanPath(file.getOriginalFilename() == null ? "file" : file.getOriginalFilename());
        String baseName = Paths.get(original).getFileName().toString().replaceAll("[^A-Za-z0-9._-]", "_");
        String storedName = UUID.randomUUID().toString().substring(0, 8) + "_" + baseName;
        Path target = targetDir.resolve(storedName).normalize();
        if (!target.startsWith(targetDir)) {
            throw new SecurityException("Invalid upload path");
        }
        try (InputStream in = file.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }
        return storedName;
    }

    public Resource loadImage(String filename) throws IOException {
        String safeName = Paths.get(filename).getFileName().toString();
        Path uploaded = imagesDir.resolve(safeName).normalize();
        if (uploaded.startsWith(imagesDir) && Files.exists(uploaded) && Files.isRegularFile(uploaded)) {
            return new UrlResource(uploaded.toUri());
        }
        ClassPathResource bundled = new ClassPathResource("static/images/" + safeName);
        if (bundled.exists()) {
            return bundled;
        }
        return new ClassPathResource("static/images/defaultprofile.png");
    }

    public byte[] loadImageBytes(String filename) throws IOException {
        Resource resource = loadImage(filename);
        try (InputStream in = resource.getInputStream()) {
            return in.readAllBytes();
        }
    }

    public Resource loadResume(String filename) throws IOException {
        String safeName = Paths.get(filename).getFileName().toString();
        Path file = resumeDir.resolve(safeName).normalize();
        if (!file.startsWith(resumeDir) || !Files.exists(file) || !Files.isRegularFile(file)) {
            return null;
        }
        return new UrlResource(file.toUri());
    }

    public Path getGeneratedPdfPath(String email) {
        String safeEmail = email.replaceAll("[^A-Za-z0-9._@-]", "_");
        return resumeDir.resolve(safeEmail + ".pdf").normalize();
    }
}
