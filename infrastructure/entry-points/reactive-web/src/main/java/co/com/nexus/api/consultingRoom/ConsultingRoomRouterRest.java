package co.com.nexus.api.consultingRoom;

import co.com.nexus.api.consultingRoom.dto.ConsultingRoomRequest;
import co.com.nexus.api.shared.exception.ErrorResponse;
import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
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
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class ConsultingRoomRouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/consulting-rooms/{branchId}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getAllConsultingRooms",
                            summary = "Obtener todas las salas de consulta de una sucursal",
                            description = "Retorna una lista paginada de todas las salas de consulta disponibles",
                            tags = {"Consulting Rooms"},
                            parameters = {
                                    @Parameter(
                                            name = "branchId",
                                            in = ParameterIn.PATH,
                                            description = "Identificador de la sucursal",
                                            required = true
                                    ),
                                    @Parameter(name = "page", in = ParameterIn.QUERY,
                                            description = "Número de página para la paginación"),
                                    @Parameter(name = "size", in = ParameterIn.QUERY,
                                            description = "Número de elementos por página"),
                                    @Parameter(name = "sortField", in = ParameterIn.QUERY,
                                            description = "Campo por el cual ordenar los resultados"),
                                    @Parameter(name = "searchKey", in = ParameterIn.QUERY,
                                            description = "Campo por el cual se filtran resultados"),
                                    @Parameter(name = "sortOrder", in = ParameterIn.QUERY,
                                            description = "Campo por el cual ordenan los elementos, puede ser 'asc' o 'desc'")
                            },
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Lista de salas de consulta obtenida exitosamente"),
                                    @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                            }
                    )
            ),
            @RouterOperation(
                    path = "/consulting-rooms/{id}",
                    method = RequestMethod.GET,
                    operation = @Operation(
                            operationId = "getConsultingRoomById",
                            summary = "Obtener sala de consulta por ID",
                            description = "Retorna una sala de consulta específica por su ID",
                            tags = {"Consulting Rooms"},
                            parameters = {
                                    @Parameter(name = "id", in = ParameterIn.PATH, required = true,
                                            description = "ID único de la sala de consulta")
                            },
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Sala de consulta encontrada",
                                            content = @Content(schema = @Schema(implementation = ConsultingRoomModel.class))),
                                    @ApiResponse(responseCode = "404", description = "Sala de consulta no encontrada",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                                    @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                            }
                    )
            ),
            @RouterOperation(
                    path = "/consulting-rooms",
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "createConsultingRoom",
                            summary = "Crear nueva sala de consulta",
                            description = "Crea una nueva sala de consulta en el sistema",
                            tags = {"Consulting Rooms"},
                            requestBody = @RequestBody(required = true,
                                    content = @Content(schema = @Schema(implementation = ConsultingRoomRequest.class))),
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Sala de consulta creada exitosamente",
                                            content = @Content(schema = @Schema(implementation = ConsultingRoomModel.class))),
                                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                                    @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                            }
                    )
            ),
            @RouterOperation(
                    path = "/consulting-rooms/{id}",
                    method = RequestMethod.PUT,
                    operation = @Operation(
                            operationId = "updateConsultingRoom",
                            summary = "Actualizar sala de consulta",
                            description = "Actualiza una sala de consulta existente",
                            tags = {"Consulting Rooms"},
                            parameters = {
                                    @Parameter(name = "id", in = ParameterIn.PATH, required = true,
                                            description = "ID único de la sala de consulta")
                            },
                            requestBody = @RequestBody(required = true,
                                    content = @Content(schema = @Schema(implementation = ConsultingRoomRequest.class))),
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Sala de consulta actualizada exitosamente",
                                            content = @Content(schema = @Schema(implementation = ConsultingRoomModel.class))),
                                    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                                    @ApiResponse(responseCode = "404", description = "Sala de consulta no encontrada",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                                    @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                            }
                    )
            ),
            @RouterOperation(
                    path = "/consulting-rooms/{id}",
                    method = RequestMethod.DELETE,
                    operation = @Operation(
                            operationId = "deleteConsultingRoom",
                            summary = "Eliminar sala de consulta",
                            description = "Elimina una sala de consulta del sistema",
                            tags = {"Consulting Rooms"},
                            parameters = {
                                    @Parameter(name = "id", in = ParameterIn.PATH, required = true,
                                            description = "ID único de la sala de consulta")
                            },
                            responses = {
                                    @ApiResponse(responseCode = "204", description = "Sala de consulta eliminada exitosamente"),
                                    @ApiResponse(responseCode = "404", description = "Sala de consulta no encontrada",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                                    @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> consultingRoomRouterFunction(ConsultingRoomHandler handler) {
        return route(GET("/consulting-rooms/{branchId}"), handler::getAllConsultingRooms)
                .andRoute(GET("/consulting-rooms/{id}"), handler::getConsultingRoomById)
                .andRoute(POST("/consulting-rooms"), handler::createConsultingRoom)
                .andRoute(PUT("/consulting-rooms/{id}"), handler::updateConsultingRoom)
                .andRoute(DELETE("/consulting-rooms/{id}"), handler::deleteConsultingRoom);
    }
}