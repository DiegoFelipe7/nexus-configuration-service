package co.com.nexus.usecase.branch;

import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.model.branch.gateways.BranchRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateBranchUseCase implements BiFunction<UUID, BranchModel, Mono<BranchModel>> {
    private final BranchRepository branchRepository;

    @Override
    public Mono<BranchModel> apply(UUID uuid, BranchModel branchModel) {
        return branchRepository.findById(uuid)
                .flatMap(existingBranch -> {
                    existingBranch.setMedicalCenterId(branchModel.getMedicalCenterId());
                    existingBranch.setName(branchModel.getName());
                    existingBranch.setAddress(branchModel.getAddress());
                    existingBranch.setCity(branchModel.getCity());
                    existingBranch.setCountry(branchModel.getCountry());
                    existingBranch.setEmail(branchModel.getEmail());
                    existingBranch.setActive(branchModel.isActive());
                    existingBranch.setUpdatedAt(LocalDateTime.now());

                    return branchRepository.save(existingBranch);
                });
    }
}