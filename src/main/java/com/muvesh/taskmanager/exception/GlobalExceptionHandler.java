package com.muvesh.taskmanager.exception;


import org.springframework.http.ResponseEntity;
//import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.muvesh.taskmanager.dto.ErrorResponse;


import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        List<String>errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getDefaultMessage())
                .toList();

        String errorMessage = String.join(", ", errors);


        ErrorResponse errorResponse = new ErrorResponse(
                400,
                errorMessage,
                java.time.LocalDateTime.now().toString()
        );

        return ResponseEntity.badRequest()
                .body(errorResponse);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex) {

        ErrorResponse errorResponse = new ErrorResponse(
                404,
                ex.getMessage(),
                java.time.LocalDateTime.now().toString());

        return ResponseEntity.status(404).body(errorResponse);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredentialsException(
            InvalidCredentialsException ex) {

        ErrorResponse errorResponse = new ErrorResponse(
                401,
                ex.getMessage(),
                java.time.LocalDateTime.now().toString()
        );

        return ResponseEntity.status(401).body(errorResponse);
    }
}
