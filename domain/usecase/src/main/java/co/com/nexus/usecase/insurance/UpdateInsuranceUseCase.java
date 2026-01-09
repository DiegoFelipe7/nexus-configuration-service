package co.com.nexus.usecase.insurance;

import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.insurance.gateways.InsuranceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateInsuranceUseCase implements BiFunction<UUID, InsuranceModel, Mono<InsuranceModel>> {
    private final InsuranceRepository insuranceRepository;

    @Override
    public Mono<InsuranceModel> apply(UUID uuid, InsuranceModel insuranceModel) {
        return insuranceRepository.findById(uuid)
                .flatMap(existingInsurance -> {
                    existingInsurance.setName(insuranceModel.getName());
                    existingInsurance.setPolicyNumber(insuranceModel.getPolicyNumber());
                    existingInsurance.setType(insuranceModel.getType());
                    existingInsurance.setActive(insuranceModel.isActive());
                    existingInsurance.setUpdatedAt(LocalDate.now());

                    return insuranceRepository.save(existingInsurance);
                });
    }
}
