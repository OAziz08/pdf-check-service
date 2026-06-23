package com.example.pdfcheck.model;

import java.util.List;

public class ScanResponse {

private String fileName;

private boolean isSafe;

private String result;

private List<String> detectedObjects;

public ScanResponse(
String fileName,
boolean isSafe,
String result,
List<String> detectedObjects
){
this.fileName=fileName;
this.isSafe=isSafe;
this.result=result;
this.detectedObjects=detectedObjects;
}

public String getFileName() {
return fileName;
}

public boolean isSafe() {
return isSafe;
}

public String getResult() {
return result;
}

public List<String> getDetectedObjects() {
return detectedObjects;
}

}