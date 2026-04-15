package com.example.report_api.infrastructure.entrypoints;

import com.example.report_api.infrastructure.entrypoints.handler.ReportHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/v1/reports/bootcamps/most-successful",
                    method = org.springframework.web.bind.annotation.RequestMethod.GET,
                    beanClass = ReportHandlerImpl.class,
                    beanMethod = "findMostSuccessfulBootcamp",
                    operation = @Operation(
                            operationId = "findMostSuccessfulBootcamp",
                            summary = "Get the bootcamp with the highest number of enrolled persons",
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Most successful bootcamp retrieved"),
                                    @ApiResponse(responseCode = "404", description = "No bootcamp reports available")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> reportRoutes(ReportHandlerImpl handler) {
        return route(POST("/api/v1/internal/reports/bootcamps"), handler::registerBootcampReport)
                .andRoute(POST("/api/v1/internal/reports/enrollments"), handler::registerEnrollmentReport)
                .andRoute(GET("/api/v1/reports/bootcamps/most-successful"), handler::findMostSuccessfulBootcamp);
    }
}
