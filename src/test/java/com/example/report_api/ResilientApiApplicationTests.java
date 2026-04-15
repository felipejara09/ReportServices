package com.example.report_api;

import com.example.report_api.domain.spi.ReportPersistencePort;
import com.example.report_api.domain.usecase.ReportUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest(classes = ResilientApiApplication.class)
class ResilientApiApplicationTests {

	@MockBean
	private ReportPersistencePort userPersistencePort;

	@Autowired
	private ReportUseCase userUseCase;

	@Test
	void contextLoads() {
	}

}
