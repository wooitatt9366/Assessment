/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.assessment.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

/**
 *
 * @author ASUS
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ThirdPartyApiServiceImpl implements ThirdPartyApiService {
    
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    
    @Override
    public JsonNode callExternalApi(String userId) {
        log.info("Calling external API with parameter: {}", userId);
        
        try {

            String url = UriComponentsBuilder.fromHttpUrl("https://jsonplaceholder.typicode.com/posts")
                    .queryParam("userId", userId)
                    .toUriString();
            
            log.info("External API URL: {}", url);
            
            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", MediaType.APPLICATION_JSON_VALUE);
            headers.set("User-Agent", "SpringBootApp");
            
            HttpEntity<?> entity = new HttpEntity<>(headers);
            
            ResponseEntity<String> response = restTemplate.exchange(
                    url, 
                    HttpMethod.GET, 
                    entity, 
                    String.class
            );
            
            log.info("External API Response Status: {}", response.getStatusCode());
            log.info("External API Response Body: {}", response.getBody());
            
            return objectMapper.readTree(response.getBody());
            
        } catch (Exception e) {
            log.error("Error calling external API: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to call external API: " + e.getMessage());
        }
    }
}
