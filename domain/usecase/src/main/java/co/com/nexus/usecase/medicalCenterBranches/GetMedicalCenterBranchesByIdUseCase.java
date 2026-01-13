package co.com.nexus.usecase.medicalCenterBranches;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.medicalCenterBranches.gateways.MedicalCenterBranchesRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetMedicalCenterBranchesByIdUseCase implements Function<UUID, Mono<MedicalCenterBranchesModel>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<MedicalCenterBranchesModel> apply(UUID id) {
        return medicalCenterBranchesRepository.findById(id);
    }
}