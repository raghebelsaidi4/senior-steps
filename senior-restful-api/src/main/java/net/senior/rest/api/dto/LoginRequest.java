package net.senior.rest.api.dto;


public class LoginRequest {
    public String role;     // ADMIN, PROVIDER or CONSUMER
    public String login;    // username, email or phone
    public String password;
}
