package co.com.nexus.usecase.medicalService;

import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetMedicalServiceByIdUseCase implements Function<UUID, Mono<MedicalServiceModel>> {
    private final MedicalServiceRepository medicalServiceRepository;

    @Override
    public Mono<MedicalServiceModel> apply(UUID id) {
        return medicalServiceRepository.findById(id);
    }
}
