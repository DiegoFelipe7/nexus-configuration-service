package co.com.nexus.api.medicalCenter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class MedicalCenterRouterRest {
    @Bean
    public RouterFunction<ServerResponse> medicalServiceRouterFunction(MedicalCenterHandler medicalCenterHandler) {
        return route(GET("medical-center"), medicalCenterHandler::getAllMedicalServices)
                .and(route(GET("medical-center/{id}"), medicalCenterHandler::getMedicalCenterById))
                .and(route(POST("medical-center"), medicalCenterHandler::createMedicalCenter))
                .and(route(PATCH("medical-center/{id}"), medicalCenterHandler::updateMedicalCenter));

    }
}
