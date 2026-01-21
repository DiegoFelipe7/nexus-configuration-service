package co.com.nexus.api.consultingRoom;

import co.com.nexus.api.config.ObjectValidator;
import co.com.nexus.api.consultingRoom.dto.ConsultingRoomRequest;
import co.com.nexus.api.consultingRoom.mapper.ConsultingRoomMapper;
import co.com.nexus.api.shared.mapper.QueryParamsMapper;
import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.usecase.consultingRoom.CreateConsultingRoomUseCase;
import co.com.nexus.usecase.consultingRoom.DeleteConsultingRoomUseCase;
import co.com.nexus.usecase.consultingRoom.GetAllConsultingRoomUseCase;
import co.com.nexus.usecase.consultingRoom.GetConsultingRoomByIdUseCase;
import co.com.nexus.usecase.consultingRoom.UpdateConsultingRoomUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ConsultingRoomHandler {
    private final CreateConsultingRoomUseCase createConsultingRoomUseCase;
    private final GetAllConsultingRoomUseCase getAllConsultingRoomUseCase;
    private final GetConsultingRoomByIdUseCase getConsultingRoomByIdUseCase;
    private final UpdateConsultingRoomUseCase updateConsultingRoomUseCase;
    private final DeleteConsultingRoomUseCase deleteConsultingRoomUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createConsultingRoom(ServerRequest request) {

        return request.bodyToFlux(ConsultingRoomRequest.class)
                .collectList()
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createConsultingRoomUseCase.apply(ConsultingRoomMapper.toModel(req)), ConsultingRoomModel.class));
    }

    public Mono<ServerResponse> getAllConsultingRooms(ServerRequest request) {
        String id = request.pathVariable("branchId");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllConsultingRoomUseCase.apply(UUID.fromString(id), QueryParamsMapper.mapToQueryParams(request)), PagingResult.class);
    }

    public Mono<ServerResponse> getConsultingRoomById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getConsultingRoomByIdUseCase.apply(UUID.fromString(id)),
                        ConsultingRoomModel.class);
    }

    public Mono<ServerResponse> updateConsultingRoom(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(ConsultingRoomRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(req -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateConsultingRoomUseCase.apply(
                                        UUID.fromString(id),
                                        ConsultingRoomMapper.toModel(req)),
                                ConsultingRoomModel.class));
    }

    public Mono<ServerResponse> deleteConsultingRoom(ServerRequest request) {
        String id = request.pathVariable("id");
        return deleteConsultingRoomUseCase.apply(UUID.fromString(id))
                .then(ServerResponse.noContent().build());
    }
}