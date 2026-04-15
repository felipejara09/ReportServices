package com.example.report_api.domain.model;

import java.util.UUID;

public record TechnologyReport(
        UUID id,
        String name
) {
}
