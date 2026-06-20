package com.faciladmin.auth.domain.service;

/**
 * Domain port for password hashing, implemented by an infrastructure adapter (BCrypt).
 */
public interface PasswordHasher {

    String hash(String rawPassword);

    boolean matches(String rawPassword, String hash);
}
