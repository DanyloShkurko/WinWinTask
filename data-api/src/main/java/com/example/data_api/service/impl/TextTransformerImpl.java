package com.example.data_api.service.impl;

import org.springframework.stereotype.Service;

import com.example.data_api.model.request.TransformRequest;
import com.example.data_api.model.response.TransformResponse;
import com.example.data_api.service.TextTransformer;

@Service
public class TextTransformerImpl implements TextTransformer {

    @Override
    public TransformResponse transformText(TransformRequest request) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < request.getText().length(); i++) {
            int decode = request.getText().charAt(i);
            if (decode == ' ') {
                result.deleteCharAt(result.length() - 1);
                result.append(" ");
            } else {
                if (i == request.getText().length() - 1) {
                    result.append(String.valueOf(decode));
                } else {
                    result.append(String.valueOf(decode)).append("-");
                }
            }
        }

        return new TransformResponse(result.toString());
    }

}
