package net.senior.spring.rest.dto;

public record TokenResponse(String token, String tokenType, long expiresIn) {
    public TokenResponse(String token, long expiresIn) {
        this(token, "Bearer", expiresIn);
    }
}
