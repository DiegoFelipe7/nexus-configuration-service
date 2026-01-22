package co.com.nexus.usecase.branch;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateBranchUseCase implements Function<MedicalCenterBranchesModel, Mono<MedicalCenterBranchesModel>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<MedicalCenterBranchesModel> apply(MedicalCenterBranchesModel medicalCenterBranchesModel) {
        return medicalCenterBranchesRepository.save(medicalCenterBranchesModel);
    }
}