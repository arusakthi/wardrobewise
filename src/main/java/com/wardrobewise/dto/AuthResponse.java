package com.wardrobewise.dto;

public class AuthResponse {

    private String token;
    private String tokenType;
    private String message;

    public AuthResponse(String token, String tokenType, String message) {
        this.token = token;
        this.tokenType = tokenType;
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public String getMessage() {
        return message;
    }
}