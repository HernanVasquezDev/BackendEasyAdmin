package com.faciladmin.business.application.dto;

import java.util.List;
import java.util.UUID;

public record UpdateBusinessProfileCommand(UUID businessProfileId, String businessName,
                                            List<String> goals, String description) {
}
