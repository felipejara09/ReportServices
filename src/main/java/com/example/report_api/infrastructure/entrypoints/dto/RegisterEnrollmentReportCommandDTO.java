package com.example.report_api.infrastructure.entrypoints.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class RegisterEnrollmentReportCommandDTO {
    private UUID bootcampId;
    private UUID personId;
    private String personName;
    private String personEmail;
    private LocalDate enrolledAt;
}
