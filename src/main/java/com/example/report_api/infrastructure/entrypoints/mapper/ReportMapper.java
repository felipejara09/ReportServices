package com.example.report_api.infrastructure.entrypoints.mapper;


import com.example.report_api.infrastructure.entrypoints.dto.RegisterBootcampReportCommandDTO;
import com.example.report_api.infrastructure.entrypoints.dto.RegisterEnrollmentReportCommandDTO;
import com.example.report_api.domain.model.*;
import com.example.report_api.infrastructure.entrypoints.dto.BootcampReportResponseDTO;
import com.example.report_api.infrastructure.entrypoints.dto.CapabilityReportDTO;
import com.example.report_api.infrastructure.entrypoints.dto.EnrolledPersonReportDTO;
import com.example.report_api.infrastructure.entrypoints.dto.TechnologyReportDTO;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ReportMapper {
    RegisterBootcampReportCommand toCommand(RegisterBootcampReportCommandDTO dto);
    RegisterEnrollmentReportCommand toCommand(RegisterEnrollmentReportCommandDTO dto);
    BootcampReportResponseDTO toResponseDto(BootcampReport report);
    CapabilityReportDTO toDto(CapabilityReport capabilityReport);
    TechnologyReportDTO toDto(TechnologyReport technologyReport);
    EnrolledPersonReportDTO toDto(EnrolledPersonReport enrolledPersonReport);
}
