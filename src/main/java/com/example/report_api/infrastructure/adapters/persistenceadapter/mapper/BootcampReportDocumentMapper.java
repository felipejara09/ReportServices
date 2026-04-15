package com.example.report_api.infrastructure.adapters.persistenceadapter.mapper;

import com.example.report_api.domain.model.BootcampReport;
import com.example.report_api.infrastructure.adapters.persistenceadapter.document.BootcampReportDocument;
import org.mapstruct.Mapper;


@Mapper(
        componentModel = "spring",
        uses = {
                CapabilityReportDocumentMapper.class,
                EnrolledPersonReportDocumentMapper.class,
                TechnologyReportDocumentMapper.class
        }
)
public interface BootcampReportDocumentMapper {

    BootcampReportDocument toDocument(BootcampReport report);

    BootcampReport toDomain(BootcampReportDocument document);
}
