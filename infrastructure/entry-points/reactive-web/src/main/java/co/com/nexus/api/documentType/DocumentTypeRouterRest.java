package co.com.nexus.api.documentType;

import co.com.nexus.model.documentType.DocumentTypeModel;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import co.com.nexus.api.documentType.dto.DocumentTypeRequest;
import co.com.nexus.api.shared.exception.ErrorResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class DocumentTypeRouterRest {
    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/document-types",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getAllDocumentTypes",
                            summary = "Obtener todos los tipos de documento",
                            description = "Retorna una lista de todos los tipos de documento disponibles",
                            tags = {"Document Type"},
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Lista de tipos de documento obtenida exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = DocumentTypeModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Error interno del servidor",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/document-types/{id}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getDocumentTypeById",
                            summary = "Obtener tipo de documento por ID",
                            description = "Retorna un tipo de documento específico basado en su ID",
                            tags = {"Document Type"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del tipo de documento",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Tipo de documento encontrado",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = DocumentTypeModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Tipo de documento no encontrado",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Error interno del servidor",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/document-types",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "createDocumentType",
                            summary = "Crear nuevo tipo de documento",
                            description = "Crea un nuevo tipo de documento con la información proporcionada",
                            tags = {"Document Type"},
                            requestBody = @RequestBody(
                                    description = "Datos del tipo de documento a crear",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = DocumentTypeRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Tipo de documento creado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = DocumentTypeModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Datos de entrada inválidos",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Error interno del servidor",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/document-types/{id}",
                    method = RequestMethod.PATCH,
                    operation = @Operation(
                            operationId = "updateDocumentType",
                            summary = "Actualizar tipo de documento",
                            description = "Actualiza parcialmente los datos de un tipo de documento existente",
                            tags = {"Document Type"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del tipo de documento a actualizar",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string")
                                    )
                            },
                            requestBody = @RequestBody(
                                    description = "Datos a actualizar del tipo de documento",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = DocumentTypeRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Tipo de documento actualizado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = DocumentTypeModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Datos de entrada inválidos",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Tipo de documento no encontrado",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Error interno del servidor",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> documentTypeRouterFunction(DocumentTypeHandler documentTypeHandler) {
        return route(GET("document-types"), documentTypeHandler::getAllDocumentTypes)
                .and(route(GET("document-types/{id}"), documentTypeHandler::getDocumentTypeById))
                .and(route(POST("document-types"), documentTypeHandler::createDocumentType))
                .and(route(PATCH("document-types/{id}"), documentTypeHandler::updateDocumentType));
    }
}
