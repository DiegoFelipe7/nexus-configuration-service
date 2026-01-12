package co.com.nexus.api.documentType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class DocumentTypeRouterRest {
    @Bean
    public RouterFunction<ServerResponse> documentTypeRouterFunction(DocumentTypeHandler documentTypeHandler) {
        return route(GET("document-types"), documentTypeHandler::getAllDocumentTypes)
                .and(route(GET("document-types/{id}"), documentTypeHandler::getDocumentTypeById))
                .and(route(POST("document-types"), documentTypeHandler::createDocumentType))
                .and(route(PATCH("document-types/{id}"), documentTypeHandler::updateDocumentType));
    }
}
