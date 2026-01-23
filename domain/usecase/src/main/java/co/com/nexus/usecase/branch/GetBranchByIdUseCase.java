package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.model.branch.gateways.BranchRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetBranchByIdUseCase implements Function<UUID, Mono<BranchModel>> {
    private final BranchRepository branchRepository;

    @Override
    public Mono<BranchModel> apply(UUID id) {
        return branchRepository.findById(id);
    }
}