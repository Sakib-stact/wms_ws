package com.wms.warehouse.infrastructure.exception;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.dto.ErrorDetails;
import com.wms.commons.exception.ActionFailedException;
import com.wms.commons.exception.NotFoundException;
import com.wms.commons.exception.ValidationFailedException;
import com.wms.commons.utils.ResponseHandler;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleNotFound(NotFoundException ex, HttpServletRequest req) {
        return new ResponseEntity<>(ResponseHandler.error(ex.getMessage(), 204, ex), HttpStatus.NO_CONTENT);
    }

    @ExceptionHandler(ValidationFailedException.class)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleValidationFailed(ValidationFailedException ex, HttpServletRequest req) {
        return new ResponseEntity<>(ResponseHandler.error(ex.getMessage(), 400, ex), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ActionFailedException.class)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleActionFailed(ActionFailedException ex, HttpServletRequest req) {
        return new ResponseEntity<>(ResponseHandler.error(ex.getMessage(), 409, ex), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        List<ErrorDetails> fields = new ArrayList<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            ErrorDetails ed = new ErrorDetails();
            ed.setPropertyName(fe.getField());
            ed.setErrorMsg(fe.getDefaultMessage());
            fields.add(ed);
        }
        return new ResponseEntity<>(ResponseHandler.error("Validation failed", 400, fields), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest req) {
        return new ResponseEntity<>(ResponseHandler.error(ex.getMessage(), 400), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleAuthorizationDeniedException(AuthorizationDeniedException ex, HttpServletRequest req) {
        return new ResponseEntity<>(ResponseHandler.error(ex.getMessage(), 401), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleUnhandled(Exception ex, HttpServletRequest req) {
        return new ResponseEntity<>(ResponseHandler.error("Unexpected error", 500, ex), HttpStatus.INTERNAL_SERVER_ERROR);
    }

}


