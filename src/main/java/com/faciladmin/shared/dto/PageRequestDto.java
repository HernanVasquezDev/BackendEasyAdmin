package com.faciladmin.shared.dto;

public record PageRequestDto(int page, int size, String sortBy, String sortDirection) {

    public static PageRequestDto defaultRequest() {
        return new PageRequestDto(0, 20, "id", "ASC");
    }
}
