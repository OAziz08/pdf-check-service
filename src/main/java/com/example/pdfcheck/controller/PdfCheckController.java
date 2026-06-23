package com.example.pdfcheck.controller;

import com.example.pdfcheck.model.ScanResponse;
import com.example.pdfcheck.service.PdfScanService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(
"/api"
)

@RequiredArgsConstructor
public class PdfCheckController {

private final PdfScanService service;

@PostMapping(
"/pdf-check"
)

public ScanResponse check(
@RequestParam(
"value="file"
)
MultipartFile file
)throws Exception{

return service.scan(
file
);

}

}