package com.example.report_api.infrastructure.adapters.persistenceadapter.mapper;

import com.example.report_api.domain.model.EnrolledPersonReport;
import com.example.report_api.infrastructure.adapters.persistenceadapter.document.EnrolledPersonReportDocument;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EnrolledPersonReportDocumentMapper {

    EnrolledPersonReportDocument toDocument(EnrolledPersonReport personReport);

    EnrolledPersonReport toDomain(EnrolledPersonReportDocument document);
}
