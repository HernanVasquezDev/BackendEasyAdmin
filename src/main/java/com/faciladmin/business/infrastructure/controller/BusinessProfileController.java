package com.faciladmin.business.infrastructure.controller;

import com.faciladmin.business.application.dto.BusinessProfileDto;
import com.faciladmin.business.application.dto.CreateBusinessProfileCommand;
import com.faciladmin.business.application.dto.UpdateBusinessProfileCommand;
import com.faciladmin.business.application.usecase.CreateBusinessProfileUseCase;
import com.faciladmin.business.application.usecase.GetBusinessProfileUseCase;
import com.faciladmin.business.application.usecase.UpdateBusinessProfileUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/business-profiles")
public class BusinessProfileController {

    private final CreateBusinessProfileUseCase createBusinessProfileUseCase;
    private final GetBusinessProfileUseCase getBusinessProfileUseCase;
    private final UpdateBusinessProfileUseCase updateBusinessProfileUseCase;

    public BusinessProfileController(CreateBusinessProfileUseCase createBusinessProfileUseCase,
                                      GetBusinessProfileUseCase getBusinessProfileUseCase,
                                      UpdateBusinessProfileUseCase updateBusinessProfileUseCase) {
        this.createBusinessProfileUseCase = createBusinessProfileUseCase;
        this.getBusinessProfileUseCase = getBusinessProfileUseCase;
        this.updateBusinessProfileUseCase = updateBusinessProfileUseCase;
    }

    @PostMapping
    public ApiResponse<BusinessProfileDto> create(@RequestBody CreateBusinessProfileCommand command) {
        return ApiResponse.ok(createBusinessProfileUseCase.execute(command));
    }

    @GetMapping("/{tenantId}")
    public ApiResponse<BusinessProfileDto> get(@PathVariable String tenantId) {
        return ApiResponse.ok(getBusinessProfileUseCase.execute(tenantId));
    }

    @PutMapping
    public ApiResponse<BusinessProfileDto> update(@RequestBody UpdateBusinessProfileCommand command) {
        return ApiResponse.ok(updateBusinessProfileUseCase.execute(command));
    }
}
