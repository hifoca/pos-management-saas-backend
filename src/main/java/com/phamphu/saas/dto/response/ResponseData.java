package com.phamphu.saas.dto.response;

import lombok.Getter;

@Getter
public class ResponseData<T> {
    private String message;
    private T data;
    private int status;


    public ResponseData(String message, T data, int status) {
        this.message = message;
        this.data = data;
        this.status = status;
    }

    public ResponseData(String message, int status) {
        this.message = message;
        this.status = status;

    }




}
