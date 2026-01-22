package co.com.nexus.api.specialty;

import co.com.nexus.api.shared.exception.ErrorResponse;
import co.com.nexus.api.specialty.dto.SpecialtyRequest;
import co.com.nexus.model.specialty.SpecialtyModel;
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

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class SpecialtyRouter {
    @Bean
    @RouterOperations({
        @RouterOperation(
            path = "/specialties",
            method = RequestMethod.POST,
            operation = @Operation(
                operationId = "createSpecialty",
                summary = "Crear nueva especialidad",
                description = "Crea una nueva especialidad médica",
                tags = {"Specialty"},
                requestBody = @RequestBody(
                    description = "Datos de la especialidad a crear",
                    required = true,
                    content = @Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(implementation = SpecialtyRequest.class)
                    )
                ),
                responses = {
                    @ApiResponse(
                        responseCode = "200",
                        description = "Especialidad creada exitosamente",
                        content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = SpecialtyModel.class)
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
            path = "/specialties/{id}",
            method = RequestMethod.GET,
            operation = @Operation(
                operationId = "getSpecialtyById",
                summary = "Obtener especialidad por ID",
                description = "Retorna una especialidad específica basada en su ID",
                tags = {"Specialty"},
                parameters = {
                    @Parameter(
                        name = "id",
                        description = "ID único de la especialidad",
                        required = true,
                        in = ParameterIn.PATH,
                        schema = @Schema(type = "string")
                    )
                },
                responses = {
                    @ApiResponse(
                        responseCode = "200",
                        description = "Especialidad encontrada",
                        content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = SpecialtyModel.class)
                        )
                    ),
                    @ApiResponse(
                        responseCode = "404",
                        description = "Especialidad no encontrada",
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
            path = "/specialties/{id}",
            method = RequestMethod.PUT,
            operation = @Operation(
                operationId = "updateSpecialty",
                summary = "Actualizar especialidad",
                description = "Actualiza los datos de una especialidad existente",
                tags = {"Specialty"},
                parameters = {
                    @Parameter(
                        name = "id",
                        description = "ID único de la especialidad a actualizar",
                        required = true,
                        in = ParameterIn.PATH,
                        schema = @Schema(type = "string")
                    )
                },
                requestBody = @RequestBody(
                    description = "Datos a actualizar de la especialidad",
                    required = true,
                    content = @Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = @Schema(implementation = SpecialtyRequest.class)
                    )
                ),
                responses = {
                    @ApiResponse(
                        responseCode = "200",
                        description = "Especialidad actualizada exitosamente",
                        content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = SpecialtyModel.class)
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
                        description = "Especialidad no encontrada",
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
            path = "/specialties/{id}",
            method = RequestMethod.DELETE,
            operation = @Operation(
                operationId = "deleteSpecialty",
                summary = "Eliminar especialidad",
                description = "Elimina una especialidad existente por su ID",
                tags = {"Specialty"},
                parameters = {
                    @Parameter(
                        name = "id",
                        description = "ID único de la especialidad a eliminar",
                        required = true,
                        in = ParameterIn.PATH,
                        schema = @Schema(type = "string")
                    )
                },
                responses = {
                    @ApiResponse(
                        responseCode = "204",
                        description = "Especialidad eliminada exitosamente"
                    ),
                    @ApiResponse(
                        responseCode = "404",
                        description = "Especialidad no encontrada",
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
    public RouterFunction<ServerResponse> specialtyRoutes(SpecialtyHandler handler) {
    return route(POST("/specialties"), handler::createSpecialty)
        .and(route(GET("/specialties/{id}"), handler::getSpecialtyById))
        .and(route(PUT("/specialties/{id}"), handler::updateSpecialty))
        .and(route(DELETE("/specialties/{id}"), handler::deleteSpecialty));
    }
}
