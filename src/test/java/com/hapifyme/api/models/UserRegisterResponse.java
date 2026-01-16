package com.hapifyme.api.models;

public class UserRegisterResponse {
    private String apiKey;
    private String userId;  // JSON returnează String

    public String getApiKey() { return apiKey; }

    public int getUserId() {   // conversie manuală
        return Integer.parseInt(userId);
    }
}
