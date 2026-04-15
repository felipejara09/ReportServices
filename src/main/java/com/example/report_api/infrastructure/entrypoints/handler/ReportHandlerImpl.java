package com.example.report_api.infrastructure.entrypoints.handler;

import com.example.report_api.domain.api.ReportServicePort;
import com.example.report_api.infrastructure.entrypoints.dto.RegisterBootcampReportCommandDTO;
import com.example.report_api.infrastructure.entrypoints.dto.RegisterEnrollmentReportCommandDTO;
import com.example.report_api.infrastructure.entrypoints.mapper.ReportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ReportHandlerImpl {

    private final ReportServicePort reportServicePort;
    private final ReportMapper reportMapper;

    public Mono<ServerResponse> registerBootcampReport(ServerRequest request) {
        return request.bodyToMono(RegisterBootcampReportCommandDTO.class)
                .map(reportMapper::toCommand)
                .flatMap(reportServicePort::registerBootcampReport)
                .then(ServerResponse.accepted().build());
    }

    public Mono<ServerResponse> registerEnrollmentReport(ServerRequest request) {
        return request.bodyToMono(RegisterEnrollmentReportCommandDTO.class)
                .map(reportMapper::toCommand)
                .flatMap(reportServicePort::registerEnrollmentReport)
                .then(ServerResponse.accepted().build());
    }

    public Mono<ServerResponse> findMostSuccessfulBootcamp(ServerRequest request) {
        return reportServicePort.findMostSuccessfulBootcamp()
                .map(reportMapper::toResponseDto)
                .flatMap(response -> ServerResponse.ok().bodyValue(response));
    }
}
