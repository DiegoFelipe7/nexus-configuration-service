package co.com.nexus.model.consultingRoom.gateways;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ConsultingRoomRepository {
    Mono<PagingResult<ConsultingRoomModel>> findAllById(UUID id, QueryParams queryParams);

    Mono<ConsultingRoomModel> findById(UUID id);

    Mono<ConsultingRoomModel> save(ConsultingRoomModel consultingRoom);

    Mono<Void> deleteById(UUID id);
}