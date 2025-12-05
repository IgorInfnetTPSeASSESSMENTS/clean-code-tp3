package com.infnet.tp3.domain.User;

import java.util.Objects;

public final class User {

    private final String name;
    private final String email;
    private final String role;

    public User(String name, String email, String role) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }

        this.name = name;
        this.email = Objects.requireNonNull(email, "Email não pode ser nulo.");
        this.role = role;
    }

    public String name() {
        return name;
    }

    public String email() {
        return email;
    }

    public String role() {
        return role;
    }

    public User updateEmail(String newEmail) {
        return new User(this.name, newEmail, this.role);
    }

    public User updateRole(String newRole) {
        return new User(this.name, this.email, newRole);
    }
}

