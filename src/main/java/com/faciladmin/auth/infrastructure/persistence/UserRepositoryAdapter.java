package com.faciladmin.auth.infrastructure.persistence;

import com.faciladmin.auth.application.mapper.UserMapper;
import com.faciladmin.auth.domain.model.User;
import com.faciladmin.auth.domain.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

/**
 * Adapter implementing the domain UserRepository port using Spring Data JPA.
 */
@Component
public class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository jpaRepository;
    private final UserMapper userMapper;

    public UserRepositoryAdapter(UserJpaRepository jpaRepository, UserMapper userMapper) {
        this.jpaRepository = jpaRepository;
        this.userMapper = userMapper;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jpaRepository.findById(id).map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmailAndTenantId(String email, String tenantId) {
        return jpaRepository.findByEmailAndTenantId(email, tenantId).map(userMapper::toDomain);
    }

    @Override
    public User save(User user) {
        return userMapper.toDomain(jpaRepository.save(userMapper.toEntity(user)));
    }
}
