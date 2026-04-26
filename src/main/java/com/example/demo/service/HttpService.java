package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;

@Service
public class HttpService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String get(String url) {
        ResponseEntity<String> response = restTemplate.exchange(
            url, HttpMethod.GET, null, String.class);
        return response.getBody();
    }

    public <T> T post(String url, Object request, Class<T> responseType) {
        ResponseEntity<T> response = restTemplate.postForEntity(url, request, responseType);
        return response.getBody();
    }

    public <T> T put(String url, Object request, Class<T> responseType) {
        ResponseEntity<T> response = restTemplate.exchange(
            url, HttpMethod.PUT, 
            new org.springframework.http.HttpEntity<>(request), 
            responseType);
        return response.getBody();
    }

    public void delete(String url) {
        restTemplate.delete(url);
    }
}