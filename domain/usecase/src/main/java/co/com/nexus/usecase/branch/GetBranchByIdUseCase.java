package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.MedicalCenterBranchesModel;
import co.com.nexus.model.branch.gateways.MedicalCenterBranchesRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetBranchByIdUseCase implements Function<UUID, Mono<MedicalCenterBranchesModel>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<MedicalCenterBranchesModel> apply(UUID id) {
        return medicalCenterBranchesRepository.findById(id);
    }
}