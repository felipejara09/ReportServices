package com.example.report_api.domain.spi;

import com.example.report_api.domain.model.BootcampReport;
import com.example.report_api.domain.model.CapabilityReport;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ReportPersistencePort {
    Mono<BootcampReport> save(BootcampReport bootcampReport);
    Mono<BootcampReport> findByBootcampId(UUID bootcampId);
    Mono<BootcampReport> findTopByEnrolledCount();
}
