package co.com.nexus.api.doctorSchedule;

import co.com.nexus.api.doctorSchedule.dto.DoctorScheduleRequest;
import co.com.nexus.api.shared.exception.ErrorResponse;
import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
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
public class DoctorScheduleRouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/doctor-schedules",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getAllDoctorSchedules",
                            summary = "Obtener todos los horarios de doctores",
                            description = "Retorna una lista paginada de todos los horarios de doctores disponibles",
                            tags = {"Doctor Schedules"},
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Lista de horarios obtenida exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = DoctorScheduleModel.class)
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
                    path = "/doctor-schedules/{id}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getDoctorScheduleById",
                            summary = "Obtener horario por ID",
                            description = "Retorna un horario específico por su ID único",
                            tags = {"Doctor Schedules"},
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
                                                    schema = @Schema(implementation = DoctorScheduleModel.class)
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
                    path = "/doctor-schedules",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "createDoctorSchedule",
                            summary = "Crear nuevo horario de doctor",
                            description = "Crea un nuevo horario para un doctor",
                            tags = {"Doctor Schedules"},
                            requestBody = @RequestBody(
                                    description = "Datos del horario a crear",
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = DoctorScheduleRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Horario creado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = DoctorScheduleModel.class)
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
                    path = "/doctor-schedules/{id}",
                    method = RequestMethod.PUT,
                    operation = @Operation(
                            operationId = "updateDoctorSchedule",
                            summary = "Actualizar horario existente",
                            description = "Actualiza un horario de doctor existente",
                            tags = {"Doctor Schedules"},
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
                                            schema = @Schema(implementation = DoctorScheduleRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Horario actualizado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = DoctorScheduleModel.class)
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
                    path = "/doctors/{doctorId}/schedules",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getDoctorSchedulesByDoctorId",
                            summary = "Obtener horarios por ID de doctor",
                            description = "Retorna todos los horarios de un doctor específico. Opcionalmente filtrar por día de la semana",
                            tags = {"Doctor Schedules"},
                            parameters = {
                                    @Parameter(
                                            name = "doctorId",
                                            description = "ID único del doctor",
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
                                                    schema = @Schema(implementation = DoctorScheduleModel.class)
                                            )
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/doctors/{doctorId}/schedules/active",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getActiveDoctorSchedulesByDoctorId",
                            summary = "Obtener horarios activos por ID de doctor",
                            description = "Retorna solo los horarios activos de un doctor específico",
                            tags = {"Doctor Schedules"},
                            parameters = {
                                    @Parameter(
                                            name = "doctorId",
                                            description = "ID único del doctor",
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
                                                    schema = @Schema(implementation = DoctorScheduleModel.class)
                                            )
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> doctorScheduleRoutes(DoctorScheduleHandler handler) {
        return route(GET("/doctor-schedules").and(accept(MediaType.APPLICATION_JSON)), handler::getAllDoctorSchedules)
                .andRoute(GET("/doctor-schedules/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::getDoctorScheduleById)
                .andRoute(POST("/doctor-schedules").and(accept(MediaType.APPLICATION_JSON)), handler::createDoctorSchedule)
                .andRoute(PUT("/doctor-schedules/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::updateDoctorSchedule)
                .andRoute(GET("/doctors/{doctorId}/schedules").and(accept(MediaType.APPLICATION_JSON)), handler::getDoctorSchedulesByDoctorId)
                .andRoute(GET("/doctors/{doctorId}/schedules/active").and(accept(MediaType.APPLICATION_JSON)), handler::getActiveDoctorSchedulesByDoctorId);
    }
}