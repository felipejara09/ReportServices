package com.example.report_api.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public record EnrolledPersonReport(
        UUID id,
        String name,
        String email,
        LocalDate enrolledAt
) {
}
