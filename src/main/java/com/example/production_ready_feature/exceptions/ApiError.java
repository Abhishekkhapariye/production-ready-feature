package com.example.production_ready_feature.exceptions;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
@Builder
public class ApiError {

    String  message;
    HttpStatus status;

}
