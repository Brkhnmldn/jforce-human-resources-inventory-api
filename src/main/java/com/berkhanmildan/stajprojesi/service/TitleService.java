package com.berkhanmildan.stajprojesi.service;

import com.berkhanmildan.stajprojesi.entity.Title;
import com.berkhanmildan.stajprojesi.repository.TitleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TitleService {

    private final TitleRepository titleRepository;

    public TitleService(TitleRepository titleRepository) {
        this.titleRepository = titleRepository;
    }

    public List<Title> getAllTitles() {
        return titleRepository.findAll();
    }

    public Title createTitle(Title newTitle) {
        return titleRepository.save(newTitle);
    }
}