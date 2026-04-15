package com.example.report_api.infrastructure.adapters.persistenceadapter.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "bootcamp_reports")
public class BootcampReportDocument {

    @Id
    private UUID bootcampId;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private Integer capabilityCount;
    private Integer technologyCount;
    private Integer enrolledCount;
    private List<CapabilityReportDocument> capabilities;
    private List<EnrolledPersonReportDocument> enrolledPersons;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
