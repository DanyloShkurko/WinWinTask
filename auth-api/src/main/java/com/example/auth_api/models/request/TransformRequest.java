package com.example.auth_api.models.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransformRequest {
    @NotEmpty(message = "It's required to input some text to process!")
    private String text;
}
