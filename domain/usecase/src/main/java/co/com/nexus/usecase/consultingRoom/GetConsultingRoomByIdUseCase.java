package co.com.nexus.usecase.consultingRoom;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetConsultingRoomByIdUseCase implements Function<UUID, Mono<ConsultingRoomModel>> {
    private final ConsultingRoomRepository consultingRoomRepository;

    @Override
    public Mono<ConsultingRoomModel> apply(UUID id) {
        return consultingRoomRepository.findById(id);
    }
}