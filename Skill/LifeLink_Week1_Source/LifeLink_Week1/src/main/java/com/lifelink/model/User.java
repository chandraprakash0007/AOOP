package com.lifelink.model;

import java.util.Objects;

public abstract class User {
    private final String id;
    private String name;
    private String email;
    private String password;

    protected User(String id, String name, String email, String password) {
        this.id = requireText(id, "ID");
        this.name = requireText(name, "Name");
        this.email = requireText(email, "Email");
        this.password = requireText(password, "Password");
    }

    private static String requireText(String value, String field) {
        Objects.requireNonNull(value, field + " cannot be null");
        String cleaned = value.trim();
        if (cleaned.isBlank()) throw new IllegalArgumentException(field + " cannot be blank");
        return cleaned;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public void updateName(String name) { this.name = requireText(name, "Name"); }
    public void updateEmail(String email) { this.email = requireText(email, "Email"); }

    // Do not expose the password through a getter. A real application should store a hash.
    protected void changePassword(String password) {
        this.password = requireText(password, "Password");
    }

    public abstract String getRole();
}
