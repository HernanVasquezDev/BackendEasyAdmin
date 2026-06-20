package com.faciladmin.reports.application.mapper;

import com.faciladmin.reports.application.dto.ReportDto;
import com.faciladmin.reports.domain.model.ReportRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReportMapper {

    ReportDto toDto(ReportRequest reportRequest);
}
