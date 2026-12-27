package net.senior.rest.api.dto;


public class TokenResponse {
    public final String token;
    public final String tokenType = "Bearer";
    public final long expiresIn;

    public TokenResponse(String token, long expiresIn) {
        this.token = token;
        this.expiresIn = expiresIn;
    }
}
