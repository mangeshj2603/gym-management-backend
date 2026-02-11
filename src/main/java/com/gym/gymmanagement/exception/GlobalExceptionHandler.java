package com.gym.gymmanagement.exception;

import com.gym.gymmanagement.dto.errorResponce.ExceptionEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
//for not found
    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ExceptionEntity> resourceNotFoundExceptionHandler(ResourceNotFound rnf,
                                                                            WebRequest webRequest) {
        ExceptionEntity ex = new ExceptionEntity(rnf.getMessage(), webRequest.getDescription(false),
                " Not Found ");
        return new ResponseEntity<>(ex, HttpStatus.NOT_FOUND);

    }

    // for validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String , String> handleMethodArgumentNotValidException(MethodArgumentNotValidException methodArgumentNotValidException)
    {
        Map<String, String> errorMap = new HashMap<>();


        methodArgumentNotValidException.getBindingResult().getAllErrors().forEach(
                error ->{
                    String fieldname= ((FieldError) error).getField();
                    String message= error.getDefaultMessage();
                    errorMap.put(fieldname,message);
                } );

        return errorMap;
    }
    // For all other errors
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleOther(Exception ex) {

        Map<String, Object> error = new HashMap<>();
        error.put("message", ex.getMessage());
        error.put("status", 400);

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

}
