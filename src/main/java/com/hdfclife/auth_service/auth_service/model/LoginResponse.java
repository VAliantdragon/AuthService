package com.hdfclife.auth_service.auth_service.model;

//public class LoginResponse {
//    private String token;
//
//    public LoginResponse(String token, String refreshTokenToken) {
//        this.token = token;
//    }
//
//    // Getter and Setter
//    public String getToken() { return token; }
//    public void setToken(String token) { this.token = token; }
//}

public class LoginResponse {
    private String accessToken;
    private String refreshToken;

    public LoginResponse(String accessToken, String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }
    // Getters and Setters...

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}