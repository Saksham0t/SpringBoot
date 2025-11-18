package com.learning.firstSpringBoot.uitils;

import com.learning.firstSpringBoot.entity.UserData;

public class ResponseStructure {

    private String message;
    private UserData details;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public UserData getDetails() {
        return details;
    }

    public void setDetails(UserData details) {
        this.details = details;
    }
}
