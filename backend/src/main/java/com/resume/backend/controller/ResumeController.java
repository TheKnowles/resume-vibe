package com.resume.backend.controller;

import com.resume.backend.entity.Resume;
import com.resume.backend.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/resumes")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeController {

    @Autowired
    private ResumeRepository resumeRepository;

    @GetMapping
    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resume> getResumeById(@PathVariable Long id) {
        Optional<Resume> resume = resumeRepository.findById(id);
        return resume.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Resume createResume(@RequestBody Resume resume) {
        return resumeRepository.save(resume);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resume> updateResume(@PathVariable Long id, @RequestBody Resume resumeDetails) {
        Optional<Resume> resume = resumeRepository.findById(id);

        if (resume.isPresent()) {
            Resume existingResume = resume.get();
            existingResume.setFirstName(resumeDetails.getFirstName());
            existingResume.setLastName(resumeDetails.getLastName());
            existingResume.setEmail(resumeDetails.getEmail());
            existingResume.setPhone(resumeDetails.getPhone());
            existingResume.setAddress(resumeDetails.getAddress());
            existingResume.setSummary(resumeDetails.getSummary());
            existingResume.setExperiences(resumeDetails.getExperiences());
            existingResume.setEducations(resumeDetails.getEducations());
            existingResume.setSkills(resumeDetails.getSkills());

            return ResponseEntity.ok(resumeRepository.save(existingResume));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteResume(@PathVariable Long id) {
        Optional<Resume> resume = resumeRepository.findById(id);

        if (resume.isPresent()) {
            resumeRepository.delete(resume.get());
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}