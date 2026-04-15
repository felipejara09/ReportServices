package com.example.report_api.domain.usecase;

import com.example.report_api.domain.constants.Constants;
import com.example.report_api.domain.enums.TechnicalMessage;
import com.example.report_api.domain.exceptions.BusinessException;
import com.example.report_api.domain.model.*;
import com.example.report_api.domain.spi.ReportPersistencePort;
import com.example.report_api.domain.api.ReportServicePort;
import com.example.report_api.domain.validation.ReportValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class ReportUseCase implements ReportServicePort {

    private final ReportPersistencePort reportPersistencePort;

    @Override
    public Mono<Void> registerBootcampReport(RegisterBootcampReportCommand command) {
        return ReportValidator.validateBootcampCommand(command)
                .flatMap(this::buildBootcampReport)
                .flatMap(reportPersistencePort::save)
                .then();
    }

    @Override
    public Mono<Void> registerEnrollmentReport(RegisterEnrollmentReportCommand command) {
        return ReportValidator.validateEnrollmentCommand(command)
                .flatMap(validCommand -> reportPersistencePort.findByBootcampId(validCommand.bootcampId())
                        .switchIfEmpty(Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_REPORT_NOT_FOUND)))
                        .flatMap(existingReport -> updateReportWithEnrollment(existingReport, validCommand))
                        .flatMap(reportPersistencePort::save)
                )
                .then();
    }

    @Override
    public Mono<BootcampReport> findMostSuccessfulBootcamp() {
        return reportPersistencePort.findTopByEnrolledCount()
                .switchIfEmpty(Mono.error(new BusinessException(TechnicalMessage.NO_BOOTCAMPS_AVAILABLE)));
    }

    private Mono<BootcampReport> buildBootcampReport(RegisterBootcampReportCommand command) {
        LocalDateTime now = LocalDateTime.now();

        return Mono.just(new BootcampReport(
                command.bootcampId(),
                normalize(command.name()),
                normalize(command.description()),
                command.launchDate(),
                command.duration(),
                command.capabilityCount(),
                command.technologyCount(),
                command.enrolledCount(),
                command.capabilities() == null ? List.of() : command.capabilities(),
                List.of(),
                now,
                now
        ));
    }

    private Mono<BootcampReport> updateReportWithEnrollment(
            BootcampReport report,
            RegisterEnrollmentReportCommand command
    ) {
        boolean alreadyExists = report.enrolledPersons().stream()
                .anyMatch(person -> person.id().equals(command.personId()));

        if (alreadyExists) {
            return Mono.just(report);
        }

        List<EnrolledPersonReport> updatedPersons = new ArrayList<>(report.enrolledPersons());
        updatedPersons.add(new EnrolledPersonReport(
                command.personId(),
                normalize(command.personName()),
                normalize(command.personEmail()),
                command.enrolledAt()
        ));

        return Mono.just(new BootcampReport(
                report.bootcampId(),
                report.name(),
                report.description(),
                report.launchDate(),
                report.duration(),
                report.capabilityCount(),
                report.technologyCount(),
                updatedPersons.size(),
                report.capabilities(),
                updatedPersons,
                report.createdAt(),
                LocalDateTime.now()
        ));
    }

    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}
