package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.gateways.BranchRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class DeleteBranchUseCase implements Function<UUID, Mono<Void>> {
    private final BranchRepository branchRepository;

    @Override
    public Mono<Void> apply(UUID id) {
        return branchRepository.deleteById(id);
    }
}