package com.resume.backend.controller;

import com.resume.backend.entity.Resume;
import com.resume.backend.repository.ResumeRepository;
import com.resume.backend.service.DocumentGenerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "http://localhost:3000")
public class DocumentController {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private DocumentGenerationService documentGenerationService;

    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> generatePDF(@PathVariable Long id) {
        Optional<Resume> resumeOpt = resumeRepository.findById(id);
        if (!resumeOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        try {
            Resume resume = resumeOpt.get();
            byte[] pdfBytes = documentGenerationService.generatePDF(resume);

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=resume.pdf");
            headers.add(HttpHeaders.CONTENT_TYPE, "application/pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/docx")
    public ResponseEntity<byte[]> generateDOCX(@PathVariable Long id) {
        Optional<Resume> resumeOpt = resumeRepository.findById(id);
        if (!resumeOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        try {
            Resume resume = resumeOpt.get();
            byte[] docxBytes = documentGenerationService.generateDOCX(resume);

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=resume.docx");
            headers.add(HttpHeaders.CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.wordprocessingml.document");

            return new ResponseEntity<>(docxBytes, headers, HttpStatus.OK);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}