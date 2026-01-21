package co.com.nexus.usecase.consultingRoom;

import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class DeleteConsultingRoomUseCase implements Function<UUID, Mono<Void>> {
    private final ConsultingRoomRepository consultingRoomRepository;

    @Override
    public Mono<Void> apply(UUID id) {
        return consultingRoomRepository.deleteById(id);
    }
}