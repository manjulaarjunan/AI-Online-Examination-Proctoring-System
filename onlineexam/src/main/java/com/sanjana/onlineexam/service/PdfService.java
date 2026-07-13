package com.sanjana.onlineexam.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.sanjana.onlineexam.entity.Result;

@Service
public class PdfService {

    public ByteArrayInputStream generateResultPdf(Result result) {

        Document document = new Document();

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {

            PdfWriter.getInstance(document, out);

            document.open();

            document.add(new Paragraph("AI Online Examination System"));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Exam Result"));
            document.add(new Paragraph("----------------------------"));

            document.add(new Paragraph("Student ID : " + result.getStudentId()));
            document.add(new Paragraph("Exam ID : " + result.getExamId()));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total Questions : " + result.getTotalQuestions()));
            document.add(new Paragraph("Correct Answers : " + result.getCorrectAnswers()));
            document.add(new Paragraph("Wrong Answers : " + result.getWrongAnswers()));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Obtained Marks : " + result.getObtainedMarks()));
            document.add(new Paragraph("Total Marks : " + result.getTotalMarks()));
            document.add(new Paragraph("Percentage : " + result.getPercentage()));
            document.add(new Paragraph("Status : " + result.getStatus()));

            document.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return new ByteArrayInputStream(out.toByteArray());

    }

}