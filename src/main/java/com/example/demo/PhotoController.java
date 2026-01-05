package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class PhotoController {

    // Le foto verranno salvate in questa cartella nel tuo PC
    private static String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/";

    @GetMapping("/")
    public String listPhotos(Model model) throws IOException {
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        // Legge i file dalla cartella e crea una lista di nomi
        List<String> photos = Files.list(uploadPath)
                .map(path -> path.getFileName().toString())
                .collect(Collectors.toList());

        model.addAttribute("photos", photos);
        return "index";
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("files") MultipartFile[] files) throws IOException {
        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                Path fileNameAndPath = Paths.get(UPLOAD_DIR, file.getOriginalFilename());
                Files.write(fileNameAndPath, file.getBytes());
            }
        }
        return "redirect:/";
    }
}