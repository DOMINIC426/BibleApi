package com.java.bibleapi.service;

import com.java.bibleapi.model.BibleResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class BibleService {
    private final RestTemplate restTemplate = new RestTemplate();

    public BibleResponse getVerse(String verse) {
        String url = "https://bible-api.com/" + verse;
        try {
            return restTemplate.getForObject(url, BibleResponse.class);
        } catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
            // Verse not found
            return new BibleResponse(verse, "Sorry, that verse could not be found.");
        } catch (org.springframework.web.client.ResourceAccessException e) {
            // API unreachable
            return new BibleResponse(verse, "Bible API service is currently unavailable. Please try again later.");
        } catch (Exception e) {
            // Generic fallback
            return new BibleResponse(verse, "An unexpected error occurred.");
        }
    }
}


