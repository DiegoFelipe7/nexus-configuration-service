package co.com.nexus.usecase.medicalservice;

import co.com.nexus.model.medicalservice.MedicalServiceModel;
import co.com.nexus.model.medicalservice.gateways.MedicalServiceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreateMedicalServiceUseCase implements Function<MedicalServiceModel, Mono<MedicalServiceModel>> {
    private final MedicalServiceRepository medicalServiceRepository;

    @Override
    public Mono<MedicalServiceModel> apply(MedicalServiceModel medicalServiceModel) {
        return medicalServiceRepository.save(medicalServiceModel);
    }
}
