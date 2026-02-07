package com.wms.commons.utils;

import com.wms.commons.dto.ApiResponse;
import com.wms.commons.dto.ErrorDetails;

import java.util.List;

public class ResponseHandler {

    public static <T> ApiResponse<T> success(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(200);
        return response;
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(200);
        response.setData(data);
        return response;
    }

    public static <T> ApiResponse<T> successList(String message, List<T> list) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(200);
        response.setDataList(list);
        return response;
    }

    public static <T> ApiResponse<T> error(String message, int status) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(status);
        return response;
    }

    public static <T> ApiResponse<T> error(String message, int status, Exception ex) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(status);
        response.setErrorDetails(List.of(new ErrorDetails(ex.getMessage())));
        return response;
    }

    public static <T> ApiResponse<T> error(String message, int status, List<ErrorDetails> exMsgList) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(status);
        response.setErrorDetails(exMsgList);
        return response;
    }

    public static <T> ApiResponse<T> conflict(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(409);
        return response;
    }

    public static <T> ApiResponse<T> invalidData(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(400);
        return response;
    }

    public static <T> ApiResponse<T> noDataFound(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setStatusCode(204);
        return response;
    }

    public static <T> ApiResponse<T> success(String message, List<T> dataList, int page, int size, long totalElements, int totalPages) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setMessage(message);
        response.setDataList(dataList);
        response.setPage(page);
        response.setSize(size);
        response.setTotalElements(totalElements);
        response.setTotalPages(totalPages);
        response.setStatusCode(200);
        return response;
    }


}
