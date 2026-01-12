package co.com.nexus.usecase.medicalCenter;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.medicalCenter.gateways.MedicalCenterRepository;
import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetMedicalCenterByIdUseCase implements Function<UUID, Mono<MedicalCenterModel>> {
    private final MedicalCenterRepository medicalCenterRepository;

    @Override
    public Mono<MedicalCenterModel> apply(UUID id) {
        return medicalCenterRepository.findById(id);
    }
}
