package com.faciladmin.finance.infrastructure.controller;

import com.faciladmin.finance.application.dto.FinancialMovementDto;
import com.faciladmin.finance.application.dto.RegisterExpenseCommand;
import com.faciladmin.finance.application.dto.RegisterIncomeCommand;
import com.faciladmin.finance.application.usecase.ListFinancialMovementsUseCase;
import com.faciladmin.finance.application.usecase.RegisterExpenseUseCase;
import com.faciladmin.finance.application.usecase.RegisterIncomeUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/finance/movements")
public class FinancialMovementController {

    private final RegisterExpenseUseCase registerExpenseUseCase;
    private final RegisterIncomeUseCase registerIncomeUseCase;
    private final ListFinancialMovementsUseCase listFinancialMovementsUseCase;

    public FinancialMovementController(RegisterExpenseUseCase registerExpenseUseCase,
                                        RegisterIncomeUseCase registerIncomeUseCase,
                                        ListFinancialMovementsUseCase listFinancialMovementsUseCase) {
        this.registerExpenseUseCase = registerExpenseUseCase;
        this.registerIncomeUseCase = registerIncomeUseCase;
        this.listFinancialMovementsUseCase = listFinancialMovementsUseCase;
    }

    @PostMapping("/expense")
    public ApiResponse<FinancialMovementDto> registerExpense(@RequestBody RegisterExpenseCommand command) {
        return ApiResponse.ok(registerExpenseUseCase.execute(command));
    }

    @PostMapping("/income")
    public ApiResponse<FinancialMovementDto> registerIncome(@RequestBody RegisterIncomeCommand command) {
        return ApiResponse.ok(registerIncomeUseCase.execute(command));
    }

    @GetMapping("/{tenantId}")
    public ApiResponse<List<FinancialMovementDto>> list(@PathVariable String tenantId) {
        return ApiResponse.ok(listFinancialMovementsUseCase.execute(tenantId));
    }
}
