package com.wms.commons.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private String message;
    private List<ErrorDetails> errorDetails;
    private Integer statusCode;
    private T data;
    private List<T> dataList;
    private Integer page;
    private Integer size;
    private Long totalElements;
    private Integer totalPages;

}
