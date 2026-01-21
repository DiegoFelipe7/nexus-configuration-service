package co.com.nexus.usecase.consultingRoom;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateConsultingRoomUseCase implements BiFunction<UUID, ConsultingRoomModel, Mono<ConsultingRoomModel>> {
    private final ConsultingRoomRepository consultingRoomRepository;

    @Override
    public Mono<ConsultingRoomModel> apply(UUID uuid, ConsultingRoomModel consultingRoomModel) {
        return consultingRoomRepository.findById(uuid)
                .flatMap(existingRoom -> {
                    existingRoom.setMedicalCenterId(consultingRoomModel.getMedicalCenterId());
                    existingRoom.setNumber(consultingRoomModel.getNumber());
                    existingRoom.setFloor(consultingRoomModel.getFloor());
                    existingRoom.setStatus(consultingRoomModel.getStatus());
                    existingRoom.setUpdatedAt(LocalDateTime.now());

                    return consultingRoomRepository.save(existingRoom);
                });
    }
}