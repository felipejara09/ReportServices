package com.example.report_api.infrastructure.adapters.persistenceadapter.mapper;

import com.example.report_api.domain.model.TechnologyReport;
import com.example.report_api.infrastructure.adapters.persistenceadapter.document.TechnologyReportDocument;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TechnologyReportDocumentMapper {

    TechnologyReportDocument toDocument(TechnologyReport technologyReport);

    TechnologyReport toDomain(TechnologyReportDocument document);
}
