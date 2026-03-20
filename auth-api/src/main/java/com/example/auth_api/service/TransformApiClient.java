package com.example.auth_api.service;

import com.example.auth_api.models.request.TransformRequest;
import com.example.auth_api.models.response.TransformResponse;

public interface TransformApiClient {
    public TransformResponse transform(TransformRequest text);
}
