package com.cguzman.springboot_project_clinica.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class ClinicException {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Error> runtimeException(Exception e){
        Error error = new Error();
        error.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setError("Error en la petición");
        error.setMessage(e.getMessage());
        return ResponseEntity.internalServerError().body(error);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Error> handleDuplicateEntry(Exception e){
        Error error = new Error();
        error.setCode(HttpStatus.CONFLICT.value());
        error.setError("Ya existe un registro con ese valor");
        error.setMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT.value()).body(error);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Error> noResourceFound(Exception e){
        Error error = new Error();
        error.setCode(HttpStatus.NOT_FOUND.value());
        error.setError("Ruta no encontrada");
        error.setMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(error);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Error> handleNoElement(Exception e){
        Error error = new Error();
        error.setCode(HttpStatus.NOT_FOUND.value());
        error.setError("Elemento no encontrado");
        error.setMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(error);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Error> handleMethodNoSupported(Exception e){
        Error error = new Error();
        error.setCode(HttpStatus.METHOD_NOT_ALLOWED.value());
        error.setError("Petición incorrecta");
        error.setMessage(e.getMessage());
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED.value()).body(error);
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<Error> handleArgumentNotValid(Exception e){
        Error error = new Error();
        error.setCode(HttpStatus.BAD_REQUEST.value());
        error.setError("Argumentos no validos");
        error.setMessage(e.getMessage());
        return ResponseEntity.badRequest().body(error);
    }
}
