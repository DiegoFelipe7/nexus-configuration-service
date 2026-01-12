package co.com.nexus.api.medicalCenter;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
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
import co.com.nexus.api.medicalCenter.dto.MedicalCenterRequest;
import co.com.nexus.api.shared.exception.ErrorResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class MedicalCenterRouterRest {
    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/medical-center",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getAllMedicalServices",
                            summary = "Obtener todos los centros médicos",
                            description = "Retorna una lista de todos los centros médicos disponibles",
                            tags = {"Medical Center"},
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Lista de centros médicos obtenida exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterModel.class)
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
                    path = "/medical-center/{id}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getMedicalCenterById",
                            summary = "Obtener centro médico por ID",
                            description = "Retorna un centro médico específico basado en su ID",
                            tags = {"Medical Center"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del centro médico",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Centro médico encontrado",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Centro médico no encontrado",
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
                    path = "/medical-center",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "createMedicalCenter",
                            summary = "Crear nuevo centro médico",
                            description = "Crea un nuevo centro médico con la información proporcionada",
                            tags = {"Medical Center"},
                            requestBody = @RequestBody(
                                    description = "Datos del centro médico a crear",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = MedicalCenterRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Centro médico creado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterModel.class)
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
                    path = "/medical-center/{id}",
                    method = RequestMethod.PATCH,
                    operation = @Operation(
                            operationId = "updateMedicalCenter",
                            summary = "Actualizar centro médico",
                            description = "Actualiza parcialmente los datos de un centro médico existente",
                            tags = {"Medical Center"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del centro médico a actualizar",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string")
                                    )
                            },
                            requestBody = @RequestBody(
                                    description = "Datos a actualizar del centro médico",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = MedicalCenterRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Centro médico actualizado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterModel.class)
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
                                            description = "Centro médico no encontrado",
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
    public RouterFunction<ServerResponse> medicalCenterRouterFunction(MedicalCenterHandler medicalCenterHandler) {
        return route(GET("medical-center"), medicalCenterHandler::getAllMedicalServices)
                .and(route(GET("medical-center/{id}"), medicalCenterHandler::getMedicalCenterById))
                .and(route(POST("medical-center"), medicalCenterHandler::createMedicalCenter))
                .and(route(PATCH("medical-center/{id}"), medicalCenterHandler::updateMedicalCenter));
    }
}
