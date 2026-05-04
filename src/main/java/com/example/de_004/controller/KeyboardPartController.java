package com.example.de_004.controller;

import com.example.de_004.model.entity.KeyboardPart;
import com.example.de_004.repository.ComponentCategoryRepository;
import com.example.de_004.service.KeyboardPartService;
import java.nio.file.Path;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Controller
public class KeyboardPartController {
    @Autowired
    private KeyboardPartService service;

    @Autowired
    private ComponentCategoryRepository categoryRepository;

    // hien thi ds
    @GetMapping("/list")
    public String list(Model model, @RequestParam(defaultValue = "0")int page) {
        Page<KeyboardPart> pageData= service.getAll(page);
        model.addAttribute("list", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());
        return "part-list";
    }

    // them moi
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("part", new KeyboardPart());
        model.addAttribute("categories", categoryRepository.findAll());
        return "part-form";
    }

    // luu
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("part")KeyboardPart part,
                       BindingResult result, @RequestParam("file")MultipartFile file, Model model)
                        throws IOException {
        if(result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "part-form";
        }
        part.setCategory(categoryRepository.findById(part.getCategory().getId()).orElse(null));

        // up anh
        if (!file.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get("E:/uploads/" + fileName);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());
            part.setPartImage(fileName);
        }

        service.save(part);
        return "redirect:/list";
    }

    // sua
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("part", service.getById(id));
        model.addAttribute("categories", categoryRepository.findAll());
        return "part-form";
    }

    // xoa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/list";
    }
}
