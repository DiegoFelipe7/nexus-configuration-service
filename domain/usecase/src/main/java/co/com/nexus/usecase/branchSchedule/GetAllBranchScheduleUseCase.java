package co.com.nexus.usecase.branchSchedule;

import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.model.branchSchedule.gateways.BranchScheduleRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllBranchScheduleUseCase implements Function<UUID, Flux<BranchScheduleModel>> {
    private final BranchScheduleRepository branchScheduleRepository;

    @Override
    public Flux<BranchScheduleModel> apply(UUID id) {
        return branchScheduleRepository.findAllById(id);
    }
}