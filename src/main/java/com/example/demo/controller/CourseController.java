package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CourseController {


    private static final Path BASE = Paths.get("uploads").toAbsolutePath().normalize();

    @GetMapping("/courses")
    public String page(Model model) throws IOException {
        List<String> files = new ArrayList<>();
        if (Files.exists(BASE)) {
            try (Stream<Path> s = Files.list(BASE)) {
                s.filter(Files::isRegularFile)
                 .map(p -> p.getFileName().toString())
                 .sorted()
                 .forEach(files::add);
            }
        }
        model.addAttribute("files", files);
        return "courses";
    }

    @GetMapping("/courses/add")
    public String addPage() {
        return "add-course";
    }

    @PostMapping("/courses/upload")
    public String upload(@RequestParam("file") MultipartFile file,
                         RedirectAttributes ra) throws IOException {
        if (file.isEmpty() || file.getOriginalFilename() == null) {
            ra.addFlashAttribute("error", "Please choose a file.");
            return "redirect:/courses/add";
        }
        Files.createDirectories(BASE);
        
        String name = Paths.get(file.getOriginalFilename()).getFileName().toString();
        Files.copy(file.getInputStream(), BASE.resolve(name), StandardCopyOption.REPLACE_EXISTING);
        ra.addFlashAttribute("info", "Uploaded: " + name);
        return "redirect:/courses";
    }

    @GetMapping("/courses/download")
    public ResponseEntity<Resource> download(@RequestParam("name") String name) {
        Path file = BASE.resolve(name).normalize();
        if (!file.startsWith(BASE) || !Files.isRegularFile(file)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment().filename(file.getFileName().toString()).build().toString())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(file));
    }

    @PostMapping("/courses/delete")
    public String delete(@RequestParam("name") String name, RedirectAttributes ra) throws IOException {
        Path file = BASE.resolve(name).normalize();
        if (file.startsWith(BASE) && Files.isRegularFile(file)) {
            Files.delete(file);
            ra.addFlashAttribute("info", "Deleted: " + name);
        }
        return "redirect:/courses";
    }
}