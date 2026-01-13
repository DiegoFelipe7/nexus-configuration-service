package co.com.nexus.usecase.medicalCenterBranches;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.medicalCenterBranches.gateways.MedicalCenterBranchesRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateMedicalCenterBranchesUseCase implements BiFunction<UUID, MedicalCenterBranchesModel, Mono<MedicalCenterBranchesModel>> {
    private final MedicalCenterBranchesRepository medicalCenterBranchesRepository;

    @Override
    public Mono<MedicalCenterBranchesModel> apply(UUID uuid, MedicalCenterBranchesModel medicalCenterBranchesModel) {
        return medicalCenterBranchesRepository.findById(uuid)
                .flatMap(existingBranch -> {
                    existingBranch.setMedicalCenterId(medicalCenterBranchesModel.getMedicalCenterId());
                    existingBranch.setName(medicalCenterBranchesModel.getName());
                    existingBranch.setAddress(medicalCenterBranchesModel.getAddress());
                    existingBranch.setCity(medicalCenterBranchesModel.getCity());
                    existingBranch.setCountry(medicalCenterBranchesModel.getCountry());
                    existingBranch.setEmail(medicalCenterBranchesModel.getEmail());
                    existingBranch.setActive(medicalCenterBranchesModel.isActive());
                    existingBranch.setUpdatedAt(LocalDateTime.now());

                    return medicalCenterBranchesRepository.save(existingBranch);
                });
    }
}