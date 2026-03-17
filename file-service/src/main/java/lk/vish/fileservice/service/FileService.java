package lk.vish.fileservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

@Service
public class FileService {

    public String uploadFile(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        try {
            File convertFile = new File("/tmp/" + originalFilename);
            file.transferTo(convertFile);
            return "File path : /tmp/" + originalFilename;
        } catch (IOException e) {
            return "Failed to upload file!";
        }
    }
}
