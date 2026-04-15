package com.example.report_api.infrastructure.adapters.persistenceadapter.mapper;

import com.example.report_api.domain.model.CapabilityReport;
import com.example.report_api.infrastructure.adapters.persistenceadapter.document.CapabilityReportDocument;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CapabilityReportDocumentMapper {

    CapabilityReportDocument toDocument(CapabilityReport capabilityReport);

    CapabilityReport toDomain(CapabilityReportDocument document);
}
