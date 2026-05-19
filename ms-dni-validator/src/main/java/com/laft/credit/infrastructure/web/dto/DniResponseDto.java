package com.laft.credit.infrastructure.web.dto;

public class DniResponseDto {
    private boolean isValid;
    private String message;

    public DniResponseDto(boolean isValid, String message) {
        this.isValid = isValid;
        this.message = message;
    }

    public boolean isValid() {
        return isValid;
    }

    public String getMessage() {
        return message;
    }
}
