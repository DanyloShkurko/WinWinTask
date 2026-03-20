package com.example.auth_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth_api.models.request.TransformRequest;
import com.example.auth_api.models.response.TransformResponse;
import com.example.auth_api.service.TransformApiClient;

import jakarta.validation.Valid;

@RequestMapping("/api/process")
@RestController
public class TransformController {
    private final TransformApiClient transformApiClient;

    public TransformController(TransformApiClient transformApiClient) {
        this.transformApiClient = transformApiClient;
    }

    @PostMapping
    public ResponseEntity<TransformResponse> transformText(@Valid @RequestBody TransformRequest request) {
        return ResponseEntity.ok(transformApiClient.transform(request));
    }
}
