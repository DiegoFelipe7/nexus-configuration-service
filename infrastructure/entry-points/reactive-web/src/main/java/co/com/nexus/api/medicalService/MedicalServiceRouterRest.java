package co.com.nexus.api.medicalService;

import co.com.nexus.model.medicalService.MedicalServiceModel;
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
import co.com.nexus.api.medicalService.dto.MedicalServiceRequest;
import co.com.nexus.api.shared.exception.ErrorResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class MedicalServiceRouterRest {
    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/medical-services",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getAllMedicalServices",
                            summary = "Obtener todos los servicios médicos",
                            description = "Retorna una lista de todos los servicios médicos disponibles",
                            tags = {"Medical Service"},
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Lista de servicios médicos obtenida exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalServiceModel.class)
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
                    path = "/medical-services/{id}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getMedicalServiceById",
                            summary = "Obtener servicio médico por ID",
                            description = "Retorna un servicio médico específico basado en su ID",
                            tags = {"Medical Service"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del servicio médico",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Servicio médico encontrado",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalServiceModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Servicio médico no encontrado",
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
                    path = "/medical-services",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "createMedicalService",
                            summary = "Crear nuevo servicio médico",
                            description = "Crea un nuevo servicio médico con la información proporcionada",
                            tags = {"Medical Service"},
                            requestBody = @RequestBody(
                                    description = "Datos del servicio médico a crear",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = MedicalServiceRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Servicio médico creado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalServiceModel.class)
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
                    path = "/medical-services/{id}",
                    method = RequestMethod.PATCH,
                    operation = @Operation(
                            operationId = "updateMedicalService",
                            summary = "Actualizar servicio médico",
                            description = "Actualiza parcialmente los datos de un servicio médico existente",
                            tags = {"Medical Service"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del servicio médico a actualizar",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string")
                                    )
                            },
                            requestBody = @RequestBody(
                                    description = "Datos a actualizar del servicio médico",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = MedicalServiceRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Servicio médico actualizado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalServiceModel.class)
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
                                            description = "Servicio médico no encontrado",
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
    public RouterFunction<ServerResponse> medicalServiceRouterFunction(MedicalServiceHandler medicalServiceHandler) {
        return route(GET("medical-services"), medicalServiceHandler::getAllMedicalServices)
                .and(route(GET("medical-services/{id}"), medicalServiceHandler::getMedicalServiceById))
                .and(route(POST("medical-services"), medicalServiceHandler::createMedicalService))
                .and(route(PATCH("medical-services/{id}"), medicalServiceHandler::updateMedicalService));
    }
}
