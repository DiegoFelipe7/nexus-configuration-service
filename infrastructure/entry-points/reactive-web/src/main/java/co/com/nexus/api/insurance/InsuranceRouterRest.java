package co.com.nexus.api.insurance;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RequestPredicates.PATCH;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class InsuranceRouterRest {
    @Bean
    public RouterFunction<ServerResponse> routerFunction(InsuranceHandler insuranceHandler) {
        return route(GET("insurances"), insuranceHandler::getAllInsurances)
                .and(route(GET("insurances/{id}"), insuranceHandler::getInsuranceById))
                .and(route(POST("insurances"), insuranceHandler::createInsurance))
                .and(route(PATCH("insurances/{id}"), insuranceHandler::updateInsurance));
    }
}
