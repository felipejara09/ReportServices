package com.example.report_api.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TechnicalMessage {

    INTERNAL_ERROR("500", "Something went wrong, please try again", ""),
    INVALID_REQUEST("400", "Bad Request, please verify data", ""),

    BOOTCAMP_ID_REQUIRED("400-1", "Bootcamp id is required", "bootcampId"),
    BOOTCAMP_NAME_REQUIRED("400-2", "Bootcamp name is required", "name"),
    BOOTCAMP_DESCRIPTION_REQUIRED("400-3", "Bootcamp description is required", "description"),
    BOOTCAMP_LAUNCH_DATE_REQUIRED("400-4", "Bootcamp launch date is required", "launchDate"),
    BOOTCAMP_DURATION_REQUIRED("400-5", "Bootcamp duration is required", "duration"),
    CAPABILITY_COUNT_REQUIRED("400-6", "Capability count is required", "capabilityCount"),
    TECHNOLOGY_COUNT_REQUIRED("400-7", "Technology count is required", "technologyCount"),
    ENROLLED_COUNT_REQUIRED("400-8", "Enrolled count is required", "enrolledCount"),
    PERSON_ID_REQUIRED("400-9", "Person id is required", "personId"),
    PERSON_NAME_REQUIRED("400-10", "Person name is required", "personName"),
    PERSON_EMAIL_REQUIRED("400-11", "Person email is required", "personEmail"),

    BOOTCAMP_REPORT_NOT_FOUND("404-1", "Bootcamp report not found", "bootcampId"),
    NO_BOOTCAMPS_AVAILABLE("404-2", "No bootcamp reports available", "");

    private final String code;
    private final String message;
    private final String param;
}