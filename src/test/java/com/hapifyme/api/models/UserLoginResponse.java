package com.hapifyme.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserLoginResponse {

    @JsonProperty("token")
    private String token;

    public UserLoginResponse() {}

    public UserLoginResponse(String token) {
        this.token = token;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
