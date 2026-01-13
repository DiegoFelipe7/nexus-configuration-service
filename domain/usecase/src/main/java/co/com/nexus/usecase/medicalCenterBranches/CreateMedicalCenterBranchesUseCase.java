package co.com.nexus.usecase.medicalCenterBranches;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.medicalCenterBranches.gateways.MedicalCenterBranchesRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreateMedicalCenterBranchesUseCase implements Function<MedicalCenterBranchesModel, Mono<MedicalCenterBranchesModel>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<MedicalCenterBranchesModel> apply(MedicalCenterBranchesModel medicalCenterBranchesModel) {
        return medicalCenterBranchesRepository.save(medicalCenterBranchesModel);
    }
}