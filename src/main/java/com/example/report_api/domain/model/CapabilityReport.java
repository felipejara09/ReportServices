package com.example.report_api.domain.model;

import java.util.List;
import java.util.UUID;

public record CapabilityReport(
        UUID id,
        String name,
        List<TechnologyReport> technologies
) {
}