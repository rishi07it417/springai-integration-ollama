package com.demo.test.ollama.advice;

import com.demo.test.ollama.model.AppChatResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class AppAdvice {

    @ExceptionHandler
    public AppChatResponse handleException(Exception e) {
        return AppChatResponse.builder().title("error").content(e.getMessage()).build();
    }
}
