package model;

import java.time.LocalDateTime;

public class PasswordRecord {

    private String platform;
    private String username;
    private String email;
    private String password;
    private LocalDateTime createdAt;

    public PasswordRecord(String platform, String email, String username, String password) {
        this.setPlatform(platform);
        this.setEmail(email);
        this.setUsername(username);
        this.setPassword(password);
        this.setCreatedAt(LocalDateTime.now());
    }

    public PasswordRecord(String platform, String email, String password) {
        this.setPlatform(platform);
        this.setEmail(email);
        this.setUsername("No proporcionado");
        this.setPassword(password);
        this.setCreatedAt(LocalDateTime.now());

    }
    //public PasswordRecord(){}

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform.toUpperCase();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}

