package com.example.report_api.domain.validation;

import com.example.report_api.domain.enums.TechnicalMessage;
import com.example.report_api.domain.exceptions.BusinessException;
import com.example.report_api.domain.model.RegisterBootcampReportCommand;
import com.example.report_api.domain.model.RegisterEnrollmentReportCommand;
import reactor.core.publisher.Mono;

public final class ReportValidator {

    private ReportValidator() {
        throw new IllegalStateException("Utility class");
    }

    public static Mono<RegisterBootcampReportCommand> validateBootcampCommand(RegisterBootcampReportCommand command) {
        if (command.bootcampId() == null) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_ID_REQUIRED));
        }
        if (command.name() == null || command.name().isBlank()) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_NAME_REQUIRED));
        }
        if (command.description() == null || command.description().isBlank()) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_DESCRIPTION_REQUIRED));
        }
        if (command.launchDate() == null) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_LAUNCH_DATE_REQUIRED));
        }
        if (command.duration() == null || command.duration() <= 0) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_DURATION_REQUIRED));
        }
        if (command.capabilityCount() == null || command.capabilityCount() < 0) {
            return Mono.error(new BusinessException(TechnicalMessage.CAPABILITY_COUNT_REQUIRED));
        }
        if (command.technologyCount() == null || command.technologyCount() < 0) {
            return Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_COUNT_REQUIRED));
        }
        if (command.enrolledCount() == null || command.enrolledCount() < 0) {
            return Mono.error(new BusinessException(TechnicalMessage.ENROLLED_COUNT_REQUIRED));
        }
        return Mono.just(command);
    }

    public static Mono<RegisterEnrollmentReportCommand> validateEnrollmentCommand(RegisterEnrollmentReportCommand command) {
        if (command.bootcampId() == null) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_ID_REQUIRED));
        }
        if (command.personId() == null) {
            return Mono.error(new BusinessException(TechnicalMessage.PERSON_ID_REQUIRED));
        }
        if (command.personName() == null || command.personName().isBlank()) {
            return Mono.error(new BusinessException(TechnicalMessage.PERSON_NAME_REQUIRED));
        }
        if (command.personEmail() == null || command.personEmail().isBlank()) {
            return Mono.error(new BusinessException(TechnicalMessage.PERSON_EMAIL_REQUIRED));
        }
        return Mono.just(command);
    }
}
