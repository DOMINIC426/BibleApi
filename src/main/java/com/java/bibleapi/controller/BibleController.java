package com.java.bibleapi.controller;

import com.java.bibleapi.model.BibleResponse;
import com.java.bibleapi.service.BibleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BibleController {
    @Autowired
    private BibleService bibleService;

    @GetMapping("/bible/{verse}")
    public BibleResponse getVerse(@PathVariable("verse") String verse){
        return bibleService.getVerse(verse);
    }


}
