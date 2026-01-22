package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.gateways.MedicalCenterBranchesRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class DeleteBranchUseCase implements Function<UUID, Mono<Void>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<Void> apply(UUID id) {
        return medicalCenterBranchesRepository.deleteById(id);
    }
}