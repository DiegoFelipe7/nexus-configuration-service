package co.com.nexus.usecase.consultingRoom;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.medicalCenter.gateways.MedicalCenterRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;

@RequiredArgsConstructor
public class CreateConsultingRoomUseCase implements Function<List<ConsultingRoomModel>, Flux<ConsultingRoomModel>> {
    private final ConsultingRoomRepository consultingRoomRepository;
    private final MedicalCenterRepository medicalCenterRepository;

    @Override
    public Flux<ConsultingRoomModel> apply(List<ConsultingRoomModel> consultingRoomModels) {
        return Flux.fromIterable(consultingRoomModels)
                .groupBy(ConsultingRoomModel::getMedicalCenterId)
                .flatMap(group -> medicalCenterRepository.findById(group.key()).thenMany(group)
                )
                .sort(Comparator
                        .comparing(ConsultingRoomModel::getFloor)
                        .thenComparing(ConsultingRoomModel::getNumber)
                )
                .flatMap(consultingRoomRepository::save);
    }

}
