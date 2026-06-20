package com.faciladmin.shared.mapper;

/**
 * Generic MapStruct-style mapping contract between domain model, entity and DTO.
 *
 * @param <D> domain model type
 * @param <E> persistence entity type
 * @param <DTO> application DTO type
 */
public interface EntityMapper<D, E, DTO> {

    E toEntity(D domain);

    D toDomain(E entity);

    DTO toDto(D domain);
}
