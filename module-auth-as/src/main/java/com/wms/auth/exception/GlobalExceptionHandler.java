package com.wms.auth.exception;

import com.wms.auth.dto.ApiResponse;
import com.wms.auth.dto.ErrorDetails;
import jakarta.servlet.ServletException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;

import java.nio.file.AccessDeniedException;
import java.sql.SQLException;
import java.util.concurrent.TimeoutException;

//@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String ERR_HEADER = "ERR_MSG";

    @ExceptionHandler(NullPointerException.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ApiResponse<ErrorDetails>> nullPointerException(NullPointerException e, WebRequest request) {
        String msg = "Error Message : " + e.getMessage();
        ErrorDetails ed = new ErrorDetails();
        HttpHeaders headers = new HttpHeaders();
        headers.add(ERR_HEADER, msg);
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage(msg);
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setData(ed);
        return new ResponseEntity<>(response, headers, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ServletException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleNoHandlerFound(ServletException e, WebRequest request) {
        String msg = "Exception: " + e.getMessage();
        ErrorDetails ed = new ErrorDetails();
        HttpHeaders headers = new HttpHeaders();
        headers.add(ERR_HEADER, msg);
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage(msg);
        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setData(ed);
        return new ResponseEntity<>(response, headers, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = {IllegalArgumentException.class, IllegalStateException.class})
    protected ResponseEntity<ApiResponse<ErrorDetails>> handleConflict(RuntimeException ex, WebRequest request) {
        String bodyOfResponse = "This should be application specific ->> " + ex.getMessage();
        ErrorDetails ed = new ErrorDetails();
        HttpHeaders headers = new HttpHeaders();
        headers.add(ERR_HEADER, bodyOfResponse);
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage(bodyOfResponse);
        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setData(ed);
        return new ResponseEntity<>(response, headers, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(InterruptedException.class)
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<ErrorDetails>> interruptedException(InterruptedException e, WebRequest request) {
        String msg = "Interrupted Exception Message =>> " + e.getMessage();
        ErrorDetails ed = new ErrorDetails();
        HttpHeaders headers = new HttpHeaders();
        headers.add(ERR_HEADER, msg);
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage(msg);
        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setData(ed);
        return new ResponseEntity<>(response, headers, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler({AccessDeniedException.class})
    @ResponseStatus(value = HttpStatus.FORBIDDEN)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleAccessDeniedException(Exception ex, WebRequest request) {
        String msg = "You Are Not Allowed for this resource";
        ErrorDetails ed = new ErrorDetails();
        HttpHeaders headers = new HttpHeaders();
        headers.add(ERR_HEADER, msg);
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage(msg);
        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setData(ed);
        return new ResponseEntity<>(response, headers, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(value = {SQLException.class})
    protected ResponseEntity<ApiResponse<ErrorDetails>> sqlException(RuntimeException ex, WebRequest request) {
        String bodyOfResponse = "SQLException Occurred: ->> " + ex.getMessage();
        ErrorDetails ed = new ErrorDetails();
        HttpHeaders headers = new HttpHeaders();
        headers.add(ERR_HEADER, bodyOfResponse);
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage(bodyOfResponse);
        response.setStatusCode(HttpStatus.NOT_FOUND.value());
        response.setData(ed);
        return new ResponseEntity<>(response, headers, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ChangeSetPersister.NotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    public ResponseEntity<ApiResponse<ErrorDetails>> notFoundException(ChangeSetPersister.NotFoundException e, WebRequest request) {
        String msg = "Error Message : " + e.getMessage();
        ErrorDetails ed = new ErrorDetails();
        HttpHeaders headers = new HttpHeaders();
        headers.add(ERR_HEADER, msg);
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage(msg);
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setData(ed);
        return new ResponseEntity<>(response, headers, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(AuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleAuthenticationException(AuthenticationException ex) {
        ErrorDetails ed = new ErrorDetails();
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage("Authentication Failed");
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setData(ed);
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }

  /*  @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseEntity<ApiResponse<ErrorDetails>> handleAccessDeniedException(AccessDeniedException ex) {

        ErrorDetails ed = new ErrorDetails();
        ed.setErrorMsg(ex != null ? ex.getMessage() : "");
        ApiResponse<ErrorDetails> response = new ApiResponse<>();
        response.setMessage("Authentication Failed");
        response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setData(ed);
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }*/

    @ExceptionHandler({TimeoutException.class})
    @ResponseStatus(HttpStatus.REQUEST_TIMEOUT)
    public void handleTimeoutException() {
    }

    //  @ExceptionHandler({ BulkheadFullException.class })
    @ResponseStatus(HttpStatus.BANDWIDTH_LIMIT_EXCEEDED)
    public void handleBulkheadFullException() {
    }


}
