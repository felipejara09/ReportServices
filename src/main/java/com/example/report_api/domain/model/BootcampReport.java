package com.example.report_api.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record BootcampReport(
        UUID bootcampId,
        String name,
        String description,
        LocalDate launchDate,
        Integer duration,
        Integer capabilityCount,
        Integer technologyCount,
        Integer enrolledCount,
        List<CapabilityReport> capabilities,
        List<EnrolledPersonReport> enrolledPersons,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}