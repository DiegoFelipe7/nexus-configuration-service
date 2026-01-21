package co.com.nexus.usecase.consultingRoom;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.BiFunction;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllConsultingRoomUseCase implements BiFunction<UUID, QueryParams, Mono<PagingResult<ConsultingRoomModel>>> {
    private final ConsultingRoomRepository consultingRoomRepository;

    @Override
    public Mono<PagingResult<ConsultingRoomModel>> apply(UUID id, QueryParams queryParams) {
        return consultingRoomRepository.findAllById(id, queryParams);
    }
}