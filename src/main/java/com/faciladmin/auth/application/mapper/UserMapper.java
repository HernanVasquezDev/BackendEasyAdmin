package com.faciladmin.auth.application.mapper;

import com.faciladmin.auth.application.dto.UserDto;
import com.faciladmin.auth.domain.model.User;
import com.faciladmin.auth.infrastructure.persistence.UserEntity;
import com.faciladmin.shared.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper extends EntityMapper<User, UserEntity, UserDto> {
}
