package com.berkhanmildan.stajprojesi.controller;

import com.berkhanmildan.stajprojesi.entity.Title;
import com.berkhanmildan.stajprojesi.service.TitleService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/titles") 
public class TitleController {

    private final TitleService titleService;

    public TitleController(TitleService titleService) {
        this.titleService = titleService;
    }

 // Tüm unvanları listeleyen endpoint.
    @GetMapping
    public List<Title> getAllTitles() {
        return titleService.getAllTitles();
    }

    // Yeni bir unvan oluşturan endpoint.
    @PostMapping
    public Title createTitle(@RequestBody Title newTitle) {
        return titleService.createTitle(newTitle);
    }
}