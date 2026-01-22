package co.com.nexus.api.specialty;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class SpecialtyRouter {
    @Bean
    public RouterFunction<ServerResponse> specialtyRoutes(SpecialtyHandler handler) {
        return RouterFunctions.route()
                .POST("/specialties", handler::createSpecialty)
                .GET("/specialties/{id}", handler::getSpecialtyById)
                .PUT("/specialties/{id}", handler::updateSpecialty)
                .DELETE("/specialties/{id}", handler::deleteSpecialty)
                .build();
    }
}
