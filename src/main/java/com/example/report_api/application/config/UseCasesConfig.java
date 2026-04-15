package com.example.report_api.application.config;

import com.example.report_api.domain.api.ReportServicePort;
import com.example.report_api.domain.spi.ReportPersistencePort;
import com.example.report_api.domain.usecase.ReportUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class UseCasesConfig {

        @Bean
        public ReportServicePort reportServicePort(ReportPersistencePort reportPersistencePort) {
                return new ReportUseCase(reportPersistencePort);
        }
}