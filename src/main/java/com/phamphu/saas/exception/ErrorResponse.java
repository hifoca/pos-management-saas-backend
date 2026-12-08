package com.phamphu.saas.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Setter
@Getter
public class ErrorResponse {
    //Xảy ra ở thời điểm nào
    private LocalDateTime timestamp;

    //Mã lỗi là gì
    private int status;

    //Lỗi xảy ra ở đâu, đường dẫn nào
    private String path;

    //Tên lỗi
    private String error;

    // Thông điệp lỗi chi tiết
    private String message;
}
