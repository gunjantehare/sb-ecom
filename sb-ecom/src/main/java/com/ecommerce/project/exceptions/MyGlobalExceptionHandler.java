package com.ecommerce.project.exceptions;

import com.ecommerce.project.payload.APIresponse;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class MyGlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<Map<String,String>>mymethodArgumentNotValid(MethodArgumentNotValidException e){
          Map<String,String> response = new HashMap<>();
          e.getBindingResult().getAllErrors().forEach(err->{
              String fieldName = ((FieldError)err).getField();
              String message = err.getDefaultMessage();
              response.put(fieldName,message);
          });
          return new ResponseEntity<Map<String,String>>(response, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIresponse>resourseNotFound(ResourceNotFoundException e){
        String message = e.getMessage();
        APIresponse apiresponse = new APIresponse(message,false);
        return new ResponseEntity<>(apiresponse,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(APIexception.class)
    public ResponseEntity<APIresponse>myApiException(APIexception e){
        String message = e.getMessage();
        APIresponse apiresponse = new APIresponse(message,false);
        return new ResponseEntity<>(apiresponse,HttpStatus.BAD_REQUEST);
    }
}
