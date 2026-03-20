package com.example.data_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_api.model.request.TransformRequest;
import com.example.data_api.model.response.TransformResponse;
import com.example.data_api.service.TextTransformer;

@RequestMapping("/api/transform")
@RestController
public class TextTransformController {

    private final TextTransformer textTransformer;

    @Autowired
    public TextTransformController(TextTransformer textTransformer) {
        this.textTransformer = textTransformer;
    }

    @PostMapping
    public ResponseEntity<TransformResponse> transform(@RequestBody TransformRequest request) {
        TransformResponse transformed = textTransformer.transformText(request);
        return ResponseEntity.ok(transformed);
    }
}
