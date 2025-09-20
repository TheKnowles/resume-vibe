package com.resume.backend.service;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.resume.backend.entity.Resume;
import com.resume.backend.entity.Experience;
import com.resume.backend.entity.Education;
import com.resume.backend.entity.Skill;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

@Service
public class DocumentGenerationService {

    public byte[] generatePDF(Resume resume) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        document.add(new Paragraph(resume.getFirstName() + " " + resume.getLastName()).setFontSize(20).setBold());
        document.add(new Paragraph(resume.getEmail()).setFontSize(12));
        document.add(new Paragraph(resume.getPhone()).setFontSize(12));
        document.add(new Paragraph(resume.getAddress()).setFontSize(12));
        document.add(new Paragraph(""));

        if (resume.getSummary() != null) {
            document.add(new Paragraph("SUMMARY").setBold());
            document.add(new Paragraph(resume.getSummary()));
            document.add(new Paragraph(""));
        }

        if (resume.getExperiences() != null && !resume.getExperiences().isEmpty()) {
            document.add(new Paragraph("EXPERIENCE").setBold());
            for (Experience exp : resume.getExperiences()) {
                document.add(new Paragraph(exp.getJobTitle() + " at " + exp.getCompany()).setBold());
                String dates = formatDates(exp.getStartDate(), exp.getEndDate());
                document.add(new Paragraph(dates + " | " + (exp.getLocation() != null ? exp.getLocation() : "")));
                if (exp.getDescription() != null) {
                    document.add(new Paragraph(exp.getDescription()));
                }
                document.add(new Paragraph(""));
            }
        }

        if (resume.getEducations() != null && !resume.getEducations().isEmpty()) {
            document.add(new Paragraph("EDUCATION").setBold());
            for (Education edu : resume.getEducations()) {
                document.add(new Paragraph(edu.getDegree() + (edu.getFieldOfStudy() != null ? " in " + edu.getFieldOfStudy() : "")).setBold());
                document.add(new Paragraph(edu.getInstitution()));
                String dates = formatDates(edu.getStartDate(), edu.getEndDate());
                document.add(new Paragraph(dates + (edu.getGpa() != null ? " | GPA: " + edu.getGpa() : "")));
                document.add(new Paragraph(""));
            }
        }

        if (resume.getSkills() != null && !resume.getSkills().isEmpty()) {
            document.add(new Paragraph("SKILLS").setBold());
            StringBuilder skills = new StringBuilder();
            for (Skill skill : resume.getSkills()) {
                if (skills.length() > 0) skills.append(", ");
                skills.append(skill.getName());
            }
            document.add(new Paragraph(skills.toString()));
        }

        document.close();
        return baos.toByteArray();
    }

    public byte[] generateDOCX(Resume resume) throws IOException {
        XWPFDocument document = new XWPFDocument();

        XWPFParagraph titleParagraph = document.createParagraph();
        XWPFRun titleRun = titleParagraph.createRun();
        titleRun.setText(resume.getFirstName() + " " + resume.getLastName());
        titleRun.setBold(true);
        titleRun.setFontSize(20);

        XWPFParagraph emailParagraph = document.createParagraph();
        emailParagraph.createRun().setText(resume.getEmail());

        XWPFParagraph phoneParagraph = document.createParagraph();
        phoneParagraph.createRun().setText(resume.getPhone());

        XWPFParagraph addressParagraph = document.createParagraph();
        addressParagraph.createRun().setText(resume.getAddress());

        document.createParagraph();

        if (resume.getSummary() != null) {
            XWPFParagraph summaryTitle = document.createParagraph();
            XWPFRun summaryTitleRun = summaryTitle.createRun();
            summaryTitleRun.setText("SUMMARY");
            summaryTitleRun.setBold(true);

            XWPFParagraph summaryParagraph = document.createParagraph();
            summaryParagraph.createRun().setText(resume.getSummary());

            document.createParagraph();
        }

        if (resume.getExperiences() != null && !resume.getExperiences().isEmpty()) {
            XWPFParagraph expTitle = document.createParagraph();
            XWPFRun expTitleRun = expTitle.createRun();
            expTitleRun.setText("EXPERIENCE");
            expTitleRun.setBold(true);

            for (Experience exp : resume.getExperiences()) {
                XWPFParagraph jobParagraph = document.createParagraph();
                XWPFRun jobRun = jobParagraph.createRun();
                jobRun.setText(exp.getJobTitle() + " at " + exp.getCompany());
                jobRun.setBold(true);

                XWPFParagraph dateParagraph = document.createParagraph();
                String dates = formatDates(exp.getStartDate(), exp.getEndDate());
                dateParagraph.createRun().setText(dates + " | " + (exp.getLocation() != null ? exp.getLocation() : ""));

                if (exp.getDescription() != null) {
                    XWPFParagraph descParagraph = document.createParagraph();
                    descParagraph.createRun().setText(exp.getDescription());
                }

                document.createParagraph();
            }
        }

        if (resume.getEducations() != null && !resume.getEducations().isEmpty()) {
            XWPFParagraph eduTitle = document.createParagraph();
            XWPFRun eduTitleRun = eduTitle.createRun();
            eduTitleRun.setText("EDUCATION");
            eduTitleRun.setBold(true);

            for (Education edu : resume.getEducations()) {
                XWPFParagraph degreeParagraph = document.createParagraph();
                XWPFRun degreeRun = degreeParagraph.createRun();
                degreeRun.setText(edu.getDegree() + (edu.getFieldOfStudy() != null ? " in " + edu.getFieldOfStudy() : ""));
                degreeRun.setBold(true);

                XWPFParagraph institutionParagraph = document.createParagraph();
                institutionParagraph.createRun().setText(edu.getInstitution());

                XWPFParagraph eduDateParagraph = document.createParagraph();
                String dates = formatDates(edu.getStartDate(), edu.getEndDate());
                eduDateParagraph.createRun().setText(dates + (edu.getGpa() != null ? " | GPA: " + edu.getGpa() : ""));

                document.createParagraph();
            }
        }

        if (resume.getSkills() != null && !resume.getSkills().isEmpty()) {
            XWPFParagraph skillsTitle = document.createParagraph();
            XWPFRun skillsTitleRun = skillsTitle.createRun();
            skillsTitleRun.setText("SKILLS");
            skillsTitleRun.setBold(true);

            StringBuilder skills = new StringBuilder();
            for (Skill skill : resume.getSkills()) {
                if (skills.length() > 0) skills.append(", ");
                skills.append(skill.getName());
            }

            XWPFParagraph skillsParagraph = document.createParagraph();
            skillsParagraph.createRun().setText(skills.toString());
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        document.write(baos);
        document.close();

        return baos.toByteArray();
    }

    private String formatDates(java.time.LocalDate startDate, java.time.LocalDate endDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM yyyy");
        String start = startDate != null ? startDate.format(formatter) : "";
        String end = endDate != null ? endDate.format(formatter) : "Present";
        return start + " - " + end;
    }
}