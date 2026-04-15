package com.example.report_api.infrastructure.adapters.persistenceadapter.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CapabilityReportDocument {
    private UUID id;
    private String name;
    private List<TechnologyReportDocument> technologies;
}
