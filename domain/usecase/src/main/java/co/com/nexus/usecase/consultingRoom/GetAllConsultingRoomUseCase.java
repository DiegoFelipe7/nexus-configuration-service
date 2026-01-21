package co.com.nexus.usecase.consultingRoom;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllConsultingRoomUseCase implements Function<QueryParams, Mono<PagingResult<ConsultingRoomModel>>> {
    private final ConsultingRoomRepository consultingRoomRepository;

    @Override
    public Mono<PagingResult<ConsultingRoomModel>> apply(QueryParams queryParams) {
        return consultingRoomRepository.findAll(queryParams);
    }
}