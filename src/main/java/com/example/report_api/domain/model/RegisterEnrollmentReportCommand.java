package com.example.report_api.domain.model;

import java.time.LocalDate;
import java.util.UUID;

public record RegisterEnrollmentReportCommand(
        UUID bootcampId,
        UUID personId,
        String personName,
        String personEmail,
        LocalDate enrolledAt
) {
}
