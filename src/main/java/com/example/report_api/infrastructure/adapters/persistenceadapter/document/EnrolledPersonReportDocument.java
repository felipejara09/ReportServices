package com.example.report_api.infrastructure.adapters.persistenceadapter.document;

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
public class EnrolledPersonReportDocument {
    private UUID id;
    private String name;
    private String email;
    private LocalDate enrolledAt;
}
