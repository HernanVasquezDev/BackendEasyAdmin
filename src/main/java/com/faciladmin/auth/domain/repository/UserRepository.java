package com.faciladmin.auth.domain.repository;

import com.faciladmin.auth.domain.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    Optional<User> findById(UUID id);

    Optional<User> findByEmailAndTenantId(String email, String tenantId);

    User save(User user);
}
