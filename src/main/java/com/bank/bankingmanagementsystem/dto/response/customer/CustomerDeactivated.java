package com.bank.bankingmanagementsystem.dto.response.customer;

import java.time.LocalDateTime;

public class CustomerDeactivated {
    private String message;
    private LocalDateTime timeStamp;

    public CustomerDeactivated(){

    }

    public CustomerDeactivated(String message, LocalDateTime timeStamp) {
        this.message = message;
        this.timeStamp = timeStamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
