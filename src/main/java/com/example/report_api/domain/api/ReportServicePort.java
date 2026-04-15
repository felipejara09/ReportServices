package com.example.report_api.domain.api;

import com.example.report_api.domain.model.BootcampReport;
import com.example.report_api.domain.model.RegisterBootcampReportCommand;
import com.example.report_api.domain.model.RegisterEnrollmentReportCommand;
import reactor.core.publisher.Mono;

public interface ReportServicePort {
    Mono<Void> registerBootcampReport(RegisterBootcampReportCommand command);
    Mono<Void> registerEnrollmentReport(RegisterEnrollmentReportCommand command);
    Mono<BootcampReport> findMostSuccessfulBootcamp();
}
