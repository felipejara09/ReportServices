package com.example.report_api.infrastructure.entrypoints.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrolledPersonReportDTO {
    private UUID id;
    private String name;
    private String email;
    private LocalDate enrolledAt;
}
