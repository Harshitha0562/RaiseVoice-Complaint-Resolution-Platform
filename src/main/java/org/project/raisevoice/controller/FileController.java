package org.project.raisevoice.controller;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/files")
public class FileController {

    @GetMapping("/complaints/{fileName:.+}")
    public ResponseEntity<Resource> getComplaintProof(
            @PathVariable String fileName) throws Exception {

        Path filePath = Paths.get(
                "uploads/complaints",
                fileName
        );

        Resource resource =
                new UrlResource(
                        filePath.toUri()
                );

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(
                        MediaType.IMAGE_JPEG
                )
                .body(resource);
    }
}