package co.com.nexus.usecase.medicalCenterBranches;

import co.com.nexus.model.medicalCenterBranches.gateways.MedicalCenterBranchesRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class DeleteMedicalCenterBranchesUseCase implements Function<UUID, Mono<Void>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<Void> apply(UUID id) {
        return medicalCenterBranchesRepository.deleteById(id);
    }
}