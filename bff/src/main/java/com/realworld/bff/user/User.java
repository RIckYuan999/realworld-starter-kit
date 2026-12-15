package com.realworld.bff.user;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private String passwordHash;
    private String bio;
    private String image;

    protected User() {
    }

    public User(String username, String email, String passwordHash) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    /**
     * 只套用非 null 的欄位；null 代表「這個欄位不改」。
     * bio 和 image 傳空字串（或全空白）代表清空，存成 null。
     */
    public void update(String username, String email, String passwordHash, String bio, String image) {
        if (username != null) {
            this.username = username;
        }
        if (email != null) {
            this.email = email;
        }
        if (passwordHash != null) {
            this.passwordHash = passwordHash;
        }
        if (bio != null) {
            this.bio = blankToNull(bio);
        }
        if (image != null) {
            this.image = blankToNull(image);
        }
    }

    private static String blankToNull(String value) {
        return value.isBlank() ? null : value;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getBio() {
        return bio;
    }

    public String getImage() {
        return image;
    }
}
