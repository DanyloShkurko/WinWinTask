package com.example.auth_api.service.impl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.auth_api.entities.ProcessingLog;
import com.example.auth_api.models.request.TransformRequest;
import com.example.auth_api.models.response.TransformResponse;
import com.example.auth_api.repository.TransformRepository;
import com.example.auth_api.repository.UserRepository;
import com.example.auth_api.service.TransformApiClient;

@Service
public class TransformApiClientImpl implements TransformApiClient {
    private final RestTemplate restTemplate;
    private final TransformRepository transformRepository;
    private final UserRepository userRepository;

    @Value("${service-b.url}")
    private String serviceBUrl;

    @Value("${service-b.internal-token}")
    private String internalToken;

    public TransformApiClientImpl(RestTemplate restTemplate, TransformRepository transformRepository,
            UserRepository userRepository) {
        this.restTemplate = restTemplate;
        this.transformRepository = transformRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TransformResponse transform(TransformRequest text) {
        String url = serviceBUrl + "/api/transform";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Internal-Token", internalToken);

        HttpEntity<TransformRequest> entity = new HttpEntity<>(text, headers);

        ResponseEntity<TransformResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                TransformResponse.class);

        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        ProcessingLog newProcessingLog = new ProcessingLog(
                null,
                userRepository.findByEmail(userDetails.getUsername()),
                text.getText(),
                response.getBody().getResult(),
                LocalDateTime.now());

        transformRepository.save(newProcessingLog);

        return response.getBody();
    }

}
