package com.example.report_api.infrastructure.adapters.persistenceadapter.repository;

import com.example.report_api.infrastructure.adapters.persistenceadapter.document.BootcampReportDocument;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import org.springframework.stereotype.Repository;


import java.util.UUID;


@Repository
public interface BootcampReportRepository extends ReactiveMongoRepository<BootcampReportDocument, UUID> {
}
