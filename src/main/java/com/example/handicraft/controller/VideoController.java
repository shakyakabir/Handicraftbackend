package com.example.handicraft.controller;

import com.example.handicraft.model.Video;
import com.example.handicraft.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/videos")
@CrossOrigin(origins = "*", maxAge = 3600, allowedHeaders = "*")
public class VideoController {

    @Autowired
    private VideoRepository videoRepository;

    @Value("${app.upload.dir:${user.home}/uploads/videos}")
    private String uploadDir;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadVideo(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("file") MultipartFile file) {

        try {
            // Validate file
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File cannot be empty");
            }

            // Validate file type
            String contentType = file.getContentType();
            String fileName = file.getOriginalFilename();

            boolean isValidVideo = false;
            if (contentType != null && (contentType.startsWith("video/") ||
                    contentType.equals("application/octet-stream"))) {
                isValidVideo = true;
            }

            if (fileName != null && fileName.toLowerCase().matches(".*\\.(mp4|avi|mkv|mov|wmv|flv|webm|m4v)$")) {
                isValidVideo = true;
            }

            if (!isValidVideo) {
                return ResponseEntity.badRequest().body("Only video files are allowed");
            }

            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String uniqueFilename = UUID.randomUUID().toString() + extension;

            // Save file to disk
            Path filePath = uploadPath.resolve(uniqueFilename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Save metadata to database
            Video video = new Video();
            video.setTitle(title);
            video.setDescription(description);
            video.setFileName(originalFilename);
            video.setFileType(file.getContentType());
            video.setFilePath(filePath.toString()); // Store file path instead of data
            video.setFileSize(file.getSize());

            Video savedVideo = videoRepository.save(video);

            return ResponseEntity.ok("Video uploaded successfully with ID: " + savedVideo.getId() +
                    ", Size: " + file.getSize() + " bytes, Path: " + uniqueFilename);

        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving video file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error uploading video: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error uploading video: " + e.getMessage());
        }
    }

    @GetMapping("/stream/{id}")
    public ResponseEntity<Resource> streamVideo(@PathVariable Long id) {
        try {
            Optional<Video> videoOptional = videoRepository.findById(id);
            if (videoOptional.isPresent()) {
                Video video = videoOptional.get();
                Path filePath = Paths.get(video.getFilePath());

                if (!Files.exists(filePath)) {
                    return ResponseEntity.notFound().build();
                }

                Resource resource = new UrlResource(filePath.toUri());

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.parseMediaType(video.getFileType()));
                headers.setContentLength(Files.size(filePath));
                headers.set("Content-Disposition", "inline; filename=\"" + video.getFileName() + "\"");

                return new ResponseEntity<>(resource, headers, HttpStatus.OK);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Video>> getAllVideos() {
        try {
            List<Video> videos = videoRepository.findAll();
            // Don't return file data, just metadata
            return ResponseEntity.ok(videos);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVideo(@PathVariable Long id) {
        try {
            Optional<Video> videoOptional = videoRepository.findById(id);
            if (videoOptional.isPresent()) {
                Video video = videoOptional.get();

                // Delete file from disk
                Path filePath = Paths.get(video.getFilePath());
                if (Files.exists(filePath)) {
                    Files.delete(filePath);
                }

                // Delete record from database
                videoRepository.deleteById(id);

                return ResponseEntity.ok("Video deleted successfully");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting video: " + e.getMessage());
        }
    }
}