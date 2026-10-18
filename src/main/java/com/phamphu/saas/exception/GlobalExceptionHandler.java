package com.phamphu.saas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException e, WebRequest webRequest){
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setTimestamp(LocalDateTime.now());
        errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
        errorResponse.setError("Invalid payload");
        Map<String, String> errorLinkHashMap = new LinkedHashMap<>();
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        for (FieldError error: fieldErrors){
            errorLinkHashMap.put(error.getField(), error.getDefaultMessage());

        }
        errorResponse.setMessage(errorLinkHashMap.toString());
        errorResponse.setPath(webRequest.getDescription(false).replace("uri=",""));
        return errorResponse;


    }

    @ExceptionHandler(InValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInValidException(InValidException exception, WebRequest webRequest) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Invalid request", exception.getMessage(), webRequest);
    }

    @ExceptionHandler(ResourceNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleResourceNotFound(ResourceNotFound exception, WebRequest webRequest) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, "Resource not found", exception.getMessage(), webRequest);
    }

    @ExceptionHandler(InsufficientStockException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleInsufficientStockException(InsufficientStockException exception, WebRequest webRequest) {
        return buildErrorResponse(HttpStatus.CONFLICT, "Insufficient stock", exception.getMessage(), webRequest);
    }

    private ErrorResponse buildErrorResponse(HttpStatus status, String error, String message, WebRequest webRequest) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setTimestamp(LocalDateTime.now());
        errorResponse.setStatus(status.value());
        errorResponse.setError(error);
        errorResponse.setMessage(message);
        errorResponse.setPath(webRequest.getDescription(false).replace("uri=", ""));
        return errorResponse;
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleBadCredentialsException(
            BadCredentialsException exception,
            WebRequest webRequest) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setTimestamp(LocalDateTime.now());
        errorResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
        errorResponse.setError("Authentication failed");
        errorResponse.setMessage("Mật khẩu hoặc email không hợp lệ");
        errorResponse.setPath(webRequest.getDescription(false).replace("uri=",""));

        return errorResponse;
    }
}
