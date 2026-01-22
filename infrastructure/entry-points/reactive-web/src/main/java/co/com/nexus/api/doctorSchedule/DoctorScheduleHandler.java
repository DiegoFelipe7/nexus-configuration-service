package co.com.nexus.api.doctorSchedule;

import co.com.nexus.api.doctorSchedule.dto.DoctorScheduleRequest;
import co.com.nexus.api.doctorSchedule.mapper.DoctorScheduleMapper;
import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.doctorSchedule.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.DayOfWeek;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DoctorScheduleHandler {
    private final CreateDoctorScheduleUseCase createDoctorScheduleUseCase;
    private final GetAllDoctorScheduleUseCase getAllDoctorScheduleUseCase;
    private final GetDoctorScheduleByIdUseCase getDoctorScheduleByIdUseCase;
    private final GetDoctorScheduleByDoctorIdUseCase getDoctorScheduleByDoctorIdUseCase;
    private final UpdateDoctorScheduleUseCase updateDoctorScheduleUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createDoctorSchedule(ServerRequest request) {
        return request.bodyToMono(DoctorScheduleRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createDoctorScheduleUseCase.apply(
                                DoctorScheduleMapper.mapToModel(req)),
                                DoctorScheduleModel.class));
    }

    public Mono<ServerResponse> getAllDoctorSchedules(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllDoctorScheduleUseCase.apply(
                        QueryParamsMapper.mapToQueryParams(request)), 
                        PagingResult.class);
    }

    public Mono<ServerResponse> getDoctorScheduleById(ServerRequest request) {
        UUID id = UUID.fromString(request.pathVariable("id"));
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getDoctorScheduleByIdUseCase.apply(id), 
                        DoctorScheduleModel.class);
    }

    public Mono<ServerResponse> getDoctorSchedulesByDoctorId(ServerRequest request) {
        UUID doctorId = UUID.fromString(request.pathVariable("doctorId"));
        
        // Verificar si se especifica un día de la semana
        return request.queryParam("dayOfWeek")
                .map(dayParam -> {
                    try {
                        DayOfWeek dayOfWeek = DayOfWeek.valueOf(dayParam.toUpperCase());
                        return ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .body(getDoctorScheduleByDoctorIdUseCase.apply(doctorId)
                                        .filter(schedule -> schedule.getDayOfWeek().equals(dayOfWeek)), 
                                        DoctorScheduleModel.class);
                    } catch (IllegalArgumentException e) {
                        return ServerResponse.badRequest()
                                .bodyValue("Invalid day of week: " + dayParam);
                    }
                })
                .orElse(ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(getDoctorScheduleByDoctorIdUseCase.apply(doctorId), 
                                DoctorScheduleModel.class));
    }

    public Mono<ServerResponse> getActiveDoctorSchedulesByDoctorId(ServerRequest request) {
        UUID doctorId = UUID.fromString(request.pathVariable("doctorId"));
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getDoctorScheduleByDoctorIdUseCase.apply(doctorId)
                        .filter(DoctorScheduleModel::isActive), 
                        DoctorScheduleModel.class);
    }

    public Mono<ServerResponse> updateDoctorSchedule(ServerRequest request) {
        UUID id = UUID.fromString(request.pathVariable("id"));
        return request.bodyToMono(DoctorScheduleRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateDoctorScheduleUseCase.apply(
                                DoctorScheduleMapper.mapToModelWithId(req, id)),
                                DoctorScheduleModel.class));
    }
}