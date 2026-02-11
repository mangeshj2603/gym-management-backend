package com.gym.gymmanagement.dto.errorResponce;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ExceptionEntity {

    LocalDateTime timeStam;
    String errorMessage;
    String errorDetail;
    String errorCode;

    public ExceptionEntity(String errorMessage, String errorDetail, String errorCode) {

        this.timeStam=LocalDateTime.now();
        this.errorMessage = errorMessage;
        this.errorDetail = errorDetail;
        this.errorCode = errorCode;
    }
}
