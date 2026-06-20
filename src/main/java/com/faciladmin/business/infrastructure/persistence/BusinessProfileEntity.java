package com.faciladmin.business.infrastructure.persistence;

import com.faciladmin.business.domain.model.BusinessSize;
import com.faciladmin.business.domain.model.IndustryType;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "business_profiles", schema = "business")
public class BusinessProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "tenant_id", nullable = false, unique = true)
    private String tenantId;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    @Enumerated(EnumType.STRING)
    @Column(name = "industry_type", nullable = false)
    private IndustryType industryType;

    @Enumerated(EnumType.STRING)
    @Column(name = "business_size")
    private BusinessSize businessSize;

    private String country;

    private String currency;

    @ElementCollection
    @CollectionTable(name = "business_profile_goals", joinColumns = @JoinColumn(name = "business_profile_id"))
    @Column(name = "goal")
    private List<String> goals;

    @Column(columnDefinition = "TEXT")
    private String description;

    protected BusinessProfileEntity() {
    }
}
