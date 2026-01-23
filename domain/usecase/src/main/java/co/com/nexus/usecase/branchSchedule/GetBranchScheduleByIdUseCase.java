package co.com.nexus.usecase.branchSchedule;

import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.model.branchSchedule.gateways.BranchScheduleRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetBranchScheduleByIdUseCase implements Function<UUID, Mono<BranchScheduleModel>> {
    private final BranchScheduleRepository branchScheduleRepository;

    @Override
    public Mono<BranchScheduleModel> apply(UUID id) {
        return branchScheduleRepository.findById(id);
    }
}