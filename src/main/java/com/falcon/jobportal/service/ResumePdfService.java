package com.falcon.jobportal.service;

import com.falcon.jobportal.dto.ResumeBuilderForm;
import com.falcon.jobportal.entity.Education;
import com.falcon.jobportal.entity.Experience;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class ResumePdfService {

    private final ProfileService profileService;
    private final StorageService storageService;

    public ResumePdfService(ProfileService profileService, StorageService storageService) {
        this.profileService = profileService;
        this.storageService = storageService;
    }

    public Path generateResumePdf(String name, String email, ResumeBuilderForm form) throws IOException, DocumentException {
        Path outputPath = storageService.getGeneratedPdfPath(email);
        Files.createDirectories(outputPath.getParent());

        List<Education> educations = profileService.getEducations(email);
        List<Experience> experiences = profileService.getExperiences(email);
        String picFilename = profileService.getProfilePic(email);

        Document document = new Document();
        try (FileOutputStream fos = new FileOutputStream(outputPath.toFile())) {
            PdfWriter.getInstance(document, fos);
            document.open();

            Paragraph title = new Paragraph("Resume", FontFactory.getFont("Arial", 18, Font.BOLD, BaseColor.RED));
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            Paragraph emptySpace = new Paragraph(" ");
            document.add(emptySpace);

            byte[] imgBytes = storageService.loadImageBytes(picFilename);
            if (imgBytes.length > 0) {
                Image image = Image.getInstance(imgBytes);
                image.scaleAbsolute(100f, 100f);
                document.add(image);
            }

            document.add(new Paragraph(name));
            document.add(new Paragraph("(" + email + ")", FontFactory.getFont("Arial", 10)));
            document.add(emptySpace);

            Font sectionFont = FontFactory.getFont("Arial", 10, Font.ITALIC, BaseColor.BLUE);

            document.add(new Paragraph("Career Objective", sectionFont));
            document.add(new Paragraph(nonNull(form.getCareer())));
            document.add(emptySpace);

            document.add(new Paragraph("Educational Qualifications", sectionFont));
            PdfPTable eduTable = new PdfPTable(4);
            eduTable.setSpacingBefore(12);
            addHeaderRow(eduTable, "Year", "School/College", "Degree", "Grade");
            for (Education edu : educations) {
                eduTable.addCell(nonNull(edu.getYear()));
                eduTable.addCell(nonNull(edu.getSchool()));
                eduTable.addCell(nonNull(edu.getDegree()));
                eduTable.addCell(nonNull(edu.getGrade()));
            }
            document.add(eduTable);
            document.add(emptySpace);

            document.add(new Paragraph("Experience", sectionFont));
            PdfPTable expTable = new PdfPTable(4);
            expTable.setSpacingBefore(12);
            addHeaderRow(expTable, "Year", "Company", "Location", "Job Title");
            for (Experience exp : experiences) {
                expTable.addCell(nonNull(exp.getYear()));
                expTable.addCell(nonNull(exp.getCompany()));
                expTable.addCell(nonNull(exp.getLocation()));
                expTable.addCell(nonNull(exp.getJobTitle()));
            }
            document.add(expTable);
            document.add(emptySpace);

            document.add(new Paragraph("Hobbies", sectionFont));
            document.add(new Paragraph(nonNull(form.getHobbies())));
            document.add(emptySpace);

            document.add(new Paragraph("Personal Information", sectionFont));
            document.add(new Paragraph("Date Of Birth : " + nonNull(form.getDob())));
            document.add(new Paragraph("Gender / Marital Status : " + nonNull(form.getGender())));
            document.add(new Paragraph("Language Proficiency : " + nonNull(form.getLanguage())));
            document.add(new Paragraph("Address : " + nonNull(form.getAddress())));
            document.add(emptySpace);

            document.add(new Paragraph("DECLARATION", sectionFont));
            document.add(new Paragraph("I do hereby declare that the above information is true to the best of my knowledge."));
            document.add(emptySpace);

            document.add(new Paragraph("Name : " + name));
            document.add(new Paragraph("Date : " + new SimpleDateFormat("dd/MM/yyyy").format(new Date())));

            document.close();
        }
        return outputPath;
    }

    private void addHeaderRow(PdfPTable table, String... headers) {
        for (String h : headers) {
            table.addCell(new PdfPCell(new Phrase(h)));
        }
    }

    private String nonNull(String s) {
        return s == null ? "" : s;
    }
}
