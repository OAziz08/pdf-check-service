package com.example.pdfcheck.service;

import com.example.pdfcheck.model.ScanResponse;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.*;

@Service
public class PdfScanService {

private static final long MAX_SIZE =
5 * 1024 * 1024;

private static final Path STORAGE =
Paths.get(
"storage/suspicious"
);

private static final List<String> DANGEROUS =
List.of(
"/JS",
"/JavaScript",
"/OpenAction",
"/AA",
"/A",
"/S",
"/EmbeddedFiles",
"/FileAttachment",
"/Collection",
"/FS",
"/F",
"/Launch",
"/Win",
"/Mac",
"/Unix",
"/RichMedia",
"/RichMediaContent",
"/RichMediaConfiguration",
"/RichMediaAnnotation"
);

public ScanResponse scan(
MultipartFile file
)throws Exception{

if(file.isEmpty()){
throw new RuntimeException(
"Файл пустой"
);
}

if(!file.getOriginalFilename()
.toLowerCase()
.endsWith(".pdf")){
throw new RuntimeException(
"Разрешён только PDF"
);
}

if(file.getSize()>MAX_SIZE){
throw new RuntimeException(
"Максимум 5MB"
);
}

String content=
new String(
file.getBytes()
);

List<String> found=
new ArrayList<>();

for(String obj:DANGEROUS){

if(content.contains(obj)){
found.add(obj);
}

}

boolean safe=
found.isEmpty();

if(!safe){

Files.createDirectories(
STORAGE
);

Files.write(
STORAGE.resolve(
file.getOriginalFilename()
),
file.getBytes()
);

}else{

Path temp=
Paths.get(
file.getOriginalFilename()
);

Files.deleteIfExists(
temp
);

}

return new ScanResponse(
file.getOriginalFilename(),
safe,
safe
?
"Небезопасные объекты не обнаружены"
:
"Обнаружены потенциально небезопасные объекты",
found
);

}

}