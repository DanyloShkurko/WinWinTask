package com.example.data_api.service;

import com.example.data_api.model.request.TransformRequest;
import com.example.data_api.model.response.TransformResponse;

public interface TextTransformer {
    public TransformResponse transformText(TransformRequest request);
}
