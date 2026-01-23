package co.com.nexus.usecase.consultingRoom;

import co.com.nexus.model.branch.gateways.BranchRepository;
import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

import java.util.*;
import java.util.function.Function;

@RequiredArgsConstructor
public class CreateConsultingRoomUseCase implements Function<List<ConsultingRoomModel>, Flux<ConsultingRoomModel>> {
    private final ConsultingRoomRepository consultingRoomRepository;
    private final BranchRepository branchRepository;

    @Override
    public Flux<ConsultingRoomModel> apply(List<ConsultingRoomModel> consultingRoomModels) {
        return Flux.fromIterable(consultingRoomModels)
                .groupBy(ConsultingRoomModel::getBranchId)
                .flatMap(group -> branchRepository.findById(group.key()).thenMany(group))
                .sort(Comparator
                        .comparing(ConsultingRoomModel::getFloor)
                        .thenComparing(ConsultingRoomModel::getNumber)
                )
                .flatMap(consultingRoomRepository::save);
    }

}
