package com.example.report_api.infrastructure.adapters.persistenceadapter;

import com.example.report_api.domain.model.BootcampReport;
import com.example.report_api.domain.spi.ReportPersistencePort;
import com.example.report_api.infrastructure.adapters.persistenceadapter.mapper.BootcampReportDocumentMapper;
import com.example.report_api.infrastructure.adapters.persistenceadapter.mapper.CapabilityReportDocumentMapper;
import com.example.report_api.infrastructure.adapters.persistenceadapter.mapper.EnrolledPersonReportDocumentMapper;
import com.example.report_api.infrastructure.adapters.persistenceadapter.mapper.TechnologyReportDocumentMapper;
import com.example.report_api.infrastructure.adapters.persistenceadapter.repository.BootcampReportRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RequiredArgsConstructor
public class ReportPersistenceAdapter implements ReportPersistencePort {

    private final BootcampReportRepository bootcampReportRepository;
    private final BootcampReportDocumentMapper bootcampReportDocumentMapper;

    @Override
    public Mono<BootcampReport> save(BootcampReport bootcampReport) {
        return bootcampReportRepository.save(
                        bootcampReportDocumentMapper.toDocument(bootcampReport)
                )
                .map(bootcampReportDocumentMapper::toDomain);
    }

    @Override
    public Mono<BootcampReport> findByBootcampId(UUID bootcampId) {
        return bootcampReportRepository.findById(bootcampId)
                .map(bootcampReportDocumentMapper::toDomain);
    }

    @Override
    public Mono<BootcampReport> findTopByEnrolledCount() {
        Sort sort = Sort.by(
                Sort.Order.desc("enrolledCount"),
                Sort.Order.asc("name")
        );

        return bootcampReportRepository.findAll(sort)
                .next()
                .map(bootcampReportDocumentMapper::toDomain);
    }
}
