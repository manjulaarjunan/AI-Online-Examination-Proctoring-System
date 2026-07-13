package com.sanjana.onlineexam.controller;

import java.io.ByteArrayInputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sanjana.onlineexam.entity.Result;
import com.sanjana.onlineexam.service.PdfService;
import com.sanjana.onlineexam.service.ResultService;

@RestController
@RequestMapping("/api/student")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @Autowired
    private ResultService resultService;

    @GetMapping("/result/{id}/pdf")
    public ResponseEntity<InputStreamResource> downloadPdf(
            @PathVariable Long id) {

        Result result = resultService.getResult(id);

        ByteArrayInputStream pdf =
                pdfService.generateResultPdf(result);

        HttpHeaders headers = new HttpHeaders();

        headers.add("Content-Disposition",
                "attachment; filename=Exam_Result.pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(pdf));

    }

}