package com.example.report_api.infrastructure.adapters.persistenceadapter.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TechnologyReportDocument {
    private UUID id;
    private String name;
}
