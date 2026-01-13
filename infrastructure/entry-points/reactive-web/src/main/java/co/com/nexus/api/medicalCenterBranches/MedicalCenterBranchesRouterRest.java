package co.com.nexus.api.medicalCenterBranches;

import co.com.nexus.api.medicalCenterBranches.dto.MedicalCenterBranchesRequest;
import co.com.nexus.api.shared.exception.ErrorResponse;
import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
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
public class MedicalCenterBranchesRouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/medical-center-branches",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getAllMedicalCenterBranches",
                            summary = "Obtener todas las sucursales de centros médicos",
                            description = "Retorna una lista paginada de todas las sucursales de centros médicos disponibles",
                            tags = {"Medical Center Branches"},
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Lista de sucursales obtenida exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterBranchesModel.class)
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
                    path = "/medical-center-branches/{id}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getMedicalCenterBranchesById",
                            summary = "Obtener sucursal por ID",
                            description = "Retorna una sucursal específica basada en su ID único",
                            tags = {"Medical Center Branches"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único de la sucursal",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string", format = "uuid")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Sucursal encontrada",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterBranchesModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Sucursal no encontrada",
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
                    path = "/medical-center-branches",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "createMedicalCenterBranches",
                            summary = "Crear nueva sucursal",
                            description = "Crea una nueva sucursal de centro médico con la información proporcionada",
                            tags = {"Medical Center Branches"},
                            requestBody = @RequestBody(
                                    description = "Datos de la sucursal a crear",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = MedicalCenterBranchesRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Sucursal creada exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterBranchesModel.class)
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
                    path = "/medical-center-branches/{id}",
                    method = RequestMethod.PATCH,
                    operation = @Operation(
                            operationId = "updateMedicalCenterBranches",
                            summary = "Actualizar sucursal",
                            description = "Actualiza parcialmente los datos de una sucursal existente",
                            tags = {"Medical Center Branches"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único de la sucursal a actualizar",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string", format = "uuid")
                                    )
                            },
                            requestBody = @RequestBody(
                                    description = "Datos a actualizar de la sucursal",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = MedicalCenterBranchesRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Sucursal actualizada exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MedicalCenterBranchesModel.class)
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
                                            description = "Sucursal no encontrada",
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
                    path = "/medical-center-branches/{id}",
                    method = RequestMethod.DELETE,
                    operation = @Operation(
                            operationId = "deleteMedicalCenterBranches",
                            summary = "Eliminar sucursal",
                            description = "Elimina una sucursal específica por su ID",
                            tags = {"Medical Center Branches"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único de la sucursal a eliminar",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string", format = "uuid")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "204",
                                            description = "Sucursal eliminada exitosamente"
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Sucursal no encontrada",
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
    public RouterFunction<ServerResponse> medicalCenterBranchesRouterFunction(MedicalCenterBranchesHandler handler) {
        return route(GET("medical-center-branches"), handler::getAllMedicalCenterBranches)
                .and(route(GET("medical-center-branches/{id}"), handler::getMedicalCenterBranchesById))
                .and(route(POST("medical-center-branches"), handler::createMedicalCenterBranches))
                .and(route(PATCH("medical-center-branches/{id}"), handler::updateMedicalCenterBranches))
                .and(route(DELETE("medical-center-branches/{id}"), handler::deleteMedicalCenterBranches));
    }
}