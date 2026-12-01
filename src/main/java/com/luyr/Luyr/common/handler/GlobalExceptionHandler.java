package com.luyr.Luyr.common.handler;

import com.luyr.Luyr.common.exceptions.ApiBadRequestException;
import com.luyr.Luyr.common.exceptions.ApiConflictException;
import com.luyr.Luyr.common.exceptions.ApiNotFoundException;
import com.luyr.Luyr.common.response.RestErrorMessage;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(ApiNotFoundException.class)
    public ResponseEntity<RestErrorMessage> apiNotFoundHandler(ApiNotFoundException e, HttpServletRequest request) {
        return response(HttpStatus.NOT_FOUND, e, request);
    }

    @ExceptionHandler(ApiConflictException.class)
    public ResponseEntity<RestErrorMessage> apiConflictHandler(ApiConflictException e, HttpServletRequest request) {
        return response(HttpStatus.CONFLICT, e, request);
    }

    @ExceptionHandler(ApiBadRequestException.class)
    public ResponseEntity<RestErrorMessage> apiBadRequestHandler(ApiBadRequestException e, HttpServletRequest request) {
        return response(HttpStatus.BAD_REQUEST, e, request);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<RestErrorMessage> illegalArgumentHandler(IllegalArgumentException e,
                                                                   HttpServletRequest request) {
        return response(HttpStatus.BAD_REQUEST, e, request);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<RestErrorMessage> dataIntegrityHandler(DataIntegrityViolationException e,
                                                                  HttpServletRequest request) {
        return response(HttpStatus.CONFLICT, "DataIntegrityViolationException",
                "Operação viola uma restrição de integridade do banco.", request);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException e,
                                                                  org.springframework.http.HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  org.springframework.web.context.request.WebRequest request) {
        StringBuilder message = new StringBuilder("Erros de validação: ");

        e.getBindingResult().getFieldErrors().forEach((error) ->
                message.append(String.format("{ %s: %s }", error.getField(), error.getDefaultMessage()))
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new RestErrorMessage(
                HttpStatus.BAD_REQUEST,
                "ValidationException",
                message.toString(),
                request.getDescription(false).replace("uri=", ""),
                LocalDateTime.now()
        ));
    }

    private ResponseEntity<RestErrorMessage> response(HttpStatus status, Exception e, HttpServletRequest request) {
        return response(status, e.getClass().getSimpleName(), e.getMessage(), request);
    }

    private ResponseEntity<RestErrorMessage> response(HttpStatus status, String error, String message,
                                                      HttpServletRequest request) {
        RestErrorMessage restErrorMessage = new RestErrorMessage(status, error, message,
                request.getRequestURI(), LocalDateTime.now());
        return ResponseEntity.status(status).body(restErrorMessage);
    }
}
