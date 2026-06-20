package com.faciladmin.sales.domain.service;

import com.faciladmin.sales.domain.model.Sale;

import java.math.BigDecimal;

public interface DiscountPolicyService {

    BigDecimal calculateDiscount(Sale sale, BigDecimal requestedPercentage);
}
