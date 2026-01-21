package co.com.nexus.api.branchSchedule;

import co.com.nexus.api.branchSchedule.dto.BranchScheduleRequest;
import co.com.nexus.api.branchSchedule.mapper.BranchScheduleMapper;
import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.branchSchedule.*;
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
public class BranchScheduleHandler {
    private final CreateBranchScheduleUseCase createBranchScheduleUseCase;
    private final GetAllBranchScheduleUseCase getAllBranchScheduleUseCase;
    private final GetBranchScheduleByIdUseCase getBranchScheduleByIdUseCase;
    private final UpdateBranchScheduleUseCase updateBranchScheduleUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createBranchSchedule(ServerRequest request) {
        return request.bodyToMono(BranchScheduleRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createBranchScheduleUseCase.apply(
                                        BranchScheduleMapper.mapToModel(req)),
                                BranchScheduleModel.class));
    }

    public Mono<ServerResponse> getAllBranchSchedules(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllBranchScheduleUseCase.apply(UUID.fromString(id)), BranchScheduleModel.class);
    }

    public Mono<ServerResponse> getBranchScheduleById(ServerRequest request) {
        UUID id = UUID.fromString(request.pathVariable("id"));
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getBranchScheduleByIdUseCase.apply(id), BranchScheduleModel.class);
    }


    public Mono<ServerResponse> updateBranchSchedule(ServerRequest request) {
        UUID id = UUID.fromString(request.pathVariable("id"));
        return request.bodyToMono(BranchScheduleRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateBranchScheduleUseCase.apply(
                                        BranchScheduleMapper.mapToModelWithId(req, id)),
                                BranchScheduleModel.class));
    }
}