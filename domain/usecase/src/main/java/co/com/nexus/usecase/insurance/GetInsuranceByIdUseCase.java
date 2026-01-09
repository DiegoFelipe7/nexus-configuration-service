package co.com.nexus.usecase.insurance;

import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.insurance.gateways.InsuranceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetInsuranceByIdUseCase implements Function<UUID, Mono<InsuranceModel>> {
    private final InsuranceRepository insuranceRepository;

    @Override
    public Mono<InsuranceModel> apply(UUID id) {
        return insuranceRepository.findById(id);
    }
}
