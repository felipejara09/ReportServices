package com.example.report_api.application.config;

import com.example.report_api.domain.spi.ReportPersistencePort;
import com.example.report_api.infrastructure.adapters.persistenceadapter.ReportPersistenceAdapter;
import com.example.report_api.infrastructure.adapters.persistenceadapter.mapper.BootcampReportDocumentMapper;
import com.example.report_api.infrastructure.adapters.persistenceadapter.repository.BootcampReportRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdaptersConfig {

    @Bean
    public ReportPersistencePort reportPersistencePort(
            BootcampReportRepository bootcampReportRepository,
            BootcampReportDocumentMapper bootcampReportDocumentMapper
    ) {
        return new ReportPersistenceAdapter(
                bootcampReportRepository,
                bootcampReportDocumentMapper
        );
    }
}
