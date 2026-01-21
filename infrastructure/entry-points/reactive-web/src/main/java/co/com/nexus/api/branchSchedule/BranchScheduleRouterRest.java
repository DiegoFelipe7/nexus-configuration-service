package co.com.nexus.api.branchSchedule;

import co.com.nexus.api.branchSchedule.dto.BranchScheduleRequest;
import co.com.nexus.api.shared.exception.ErrorResponse;
import co.com.nexus.model.branchSchedule.BranchScheduleModel;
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
public class BranchScheduleRouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/branch-schedules",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getAllBranchSchedules",
                            summary = "Obtener todos los horarios de sucursales",
                            description = "Retorna una lista paginada de todos los horarios de sucursales disponibles",
                            tags = {"Branch Schedules"},
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Lista de horarios obtenida exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BranchScheduleModel.class)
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
                    path = "/branch-schedules/{id}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getBranchScheduleById",
                            summary = "Obtener horario por ID",
                            description = "Retorna un horario específico por su ID único",
                            tags = {"Branch Schedules"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del horario",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string", format = "uuid")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Horario encontrado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BranchScheduleModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Horario no encontrado",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/branch-schedules",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "createBranchSchedule",
                            summary = "Crear nuevo horario de sucursal",
                            description = "Crea un nuevo horario para una sucursal médica",
                            tags = {"Branch Schedules"},
                            requestBody = @RequestBody(
                                    description = "Datos del horario a crear",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = BranchScheduleRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Horario creado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BranchScheduleModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Datos de entrada inválidos",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/branch-schedules/{id}",
                    method = RequestMethod.PUT,
                    operation = @Operation(
                            operationId = "updateBranchSchedule",
                            summary = "Actualizar horario existente",
                            description = "Actualiza un horario de sucursal existente",
                            tags = {"Branch Schedules"},
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del horario a actualizar",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string", format = "uuid")
                                    )
                            },
                            requestBody = @RequestBody(
                                    description = "Datos actualizados del horario",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = BranchScheduleRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Horario actualizado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BranchScheduleModel.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Horario no encontrado",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = ErrorResponse.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/branches/{branchId}/schedules",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getBranchSchedulesByBranchId",
                            summary = "Obtener horarios por ID de sucursal",
                            description = "Retorna todos los horarios de una sucursal específica. Opcionalmente filtrar por día de la semana",
                            tags = {"Branch Schedules"},
                            parameters = {
                                    @Parameter(
                                            name = "branchId",
                                            description = "ID único de la sucursal",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string", format = "uuid")
                                    ),
                                    @Parameter(
                                            name = "dayOfWeek",
                                            description = "Día de la semana para filtrar (MONDAY, TUESDAY, etc.)",
                                            required = false,
                                            in = ParameterIn.QUERY,
                                            schema = @Schema(type = "string")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Horarios obtenidos exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BranchScheduleModel.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/branches/{branchId}/schedules/active",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getActiveBranchSchedulesByBranchId",
                            summary = "Obtener horarios activos por ID de sucursal",
                            description = "Retorna solo los horarios activos de una sucursal específica",
                            tags = {"Branch Schedules"},
                            parameters = {
                                    @Parameter(
                                            name = "branchId",
                                            description = "ID único de la sucursal",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            schema = @Schema(type = "string", format = "uuid")
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Horarios activos obtenidos exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BranchScheduleModel.class)
                                            )
                                    )
                            }
                    )
            )
    })

    public RouterFunction<ServerResponse> branchScheduleRoutes(BranchScheduleHandler handler) {
        return route(GET("/branch-schedules/{branchId}"), handler::getAllBranchSchedules)
                .andRoute(GET("/branch-schedules/{id}"), handler::getBranchScheduleById)
                .andRoute(POST("/branch-schedules"), handler::createBranchSchedule)
                .andRoute(PUT("/branch-schedules/{id}"), handler::updateBranchSchedule);
    }
}