package co.com.nexus.api.medicalservice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class MedicalServiceRouterRest {
    @Bean
    public RouterFunction<ServerResponse> medicalServiceRouterFunction(MedicalServiceHandler medicalServiceHandler) {
        return route(GET("medical-services"), medicalServiceHandler::getAllMedicalServices)
                .and(route(GET("medical-services/{id}"), medicalServiceHandler::getMedicalServiceById))
                .and(route(POST("medical-services"), medicalServiceHandler::createMedicalService))
                .and(route(PATCH("medical-services/{id}"), medicalServiceHandler::updateMedicalService));
    }
}
