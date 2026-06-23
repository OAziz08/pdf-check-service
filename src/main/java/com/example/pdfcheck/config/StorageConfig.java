package com.example.pdfcheck.config;

import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class StorageConfig {

    public StorageConfig() {
        new File("storage/suspicious").mkdirs();
    }
}