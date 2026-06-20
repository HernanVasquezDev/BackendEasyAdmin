package com.faciladmin.analytics.infrastructure.persistence;

import com.faciladmin.analytics.domain.model.*;
import com.faciladmin.analytics.domain.repository.AnalyticsQueryRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Implements analytical aggregations using native SQL / JPQL projections against PostgreSQL.
 * Query implementations to be added at development stage.
 */
@Component
public class AnalyticsQueryRepositoryAdapter implements AnalyticsQueryRepository {

    private final JdbcTemplate jdbcTemplate;

    public AnalyticsQueryRepositoryAdapter(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public ProfitabilityAnalysis getProfitabilityAnalysis(String tenantId) {
        throw new UnsupportedOperationException("To be implemented");
    }

    @Override
    public CashFlowAnalysis getCashFlowAnalysis(String tenantId) {
        throw new UnsupportedOperationException("To be implemented");
    }

    @Override
    public InventoryHealth getInventoryHealth(String tenantId) {
        throw new UnsupportedOperationException("To be implemented");
    }

    @Override
    public List<ProductPerformance> getBestSellingProducts(String tenantId, int limit) {
        throw new UnsupportedOperationException("To be implemented");
    }

    @Override
    public List<ProductPerformance> getLowRotationProducts(String tenantId, int limit) {
        throw new UnsupportedOperationException("To be implemented");
    }

    @Override
    public BreakEvenAnalysis getBreakEvenAnalysis(String tenantId) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
