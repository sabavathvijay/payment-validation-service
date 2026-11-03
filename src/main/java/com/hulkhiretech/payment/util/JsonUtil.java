package com.hulkhiretech.payment.util;

import java.io.IOException;
import java.util.LinkedHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payment.dto.ErrorResponse;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@Component 
public class JsonUtil {

ObjectMapper objectMapper;

public JsonUtil(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
}

      public String prepareFormattedJson(String body) {
    
        try {
            LinkedHashMap<String, Object> map = objectMapper.readValue(body, LinkedHashMap.class);
            return objectMapper.writeValueAsString(map);
        } catch (IOException e) {
            
            log.error("Error while preparing formatted JSON: {}", e.getMessage());
            throw new RuntimeException("Failed to prepare formatted JSON", e);
        }

    }

    

     public void writeErrorResponse(HttpServletResponse response,
            String errorCode, String errorMessage)
            throws IOException {

        ErrorResponse errorResponse = new ErrorResponse(errorCode, errorMessage);

        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");


        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.writeValue(response.getWriter(), errorResponse);

    }

}
