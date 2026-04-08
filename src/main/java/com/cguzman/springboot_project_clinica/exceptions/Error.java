package com.cguzman.springboot_project_clinica.exceptions;

import java.time.LocalDateTime;

public class Error {
    private Integer code;
    private String message;
    private String error;
    private LocalDateTime date = LocalDateTime.now();

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
