package co.com.nexus.usecase.medicalservice;

import co.com.nexus.model.medicalservice.MedicalServiceModel;
import co.com.nexus.model.medicalservice.gateways.MedicalServiceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateMedicalServiceUseCase implements BiFunction<UUID, MedicalServiceModel, Mono<MedicalServiceModel>> {
    private final MedicalServiceRepository medicalServiceRepository;

    @Override
    public Mono<MedicalServiceModel> apply(UUID uuid, MedicalServiceModel medicalServiceModel) {
        return medicalServiceRepository.findById(uuid)
                .flatMap(existingMedicalService -> {
                    existingMedicalService.setCode(medicalServiceModel.getCode());
                    existingMedicalService.setName(medicalServiceModel.getName());
                    existingMedicalService.setDescription(medicalServiceModel.getDescription());
                    existingMedicalService.setActive(medicalServiceModel.isActive());
                    existingMedicalService.setUpdatedAt(LocalDate.now());

                    return medicalServiceRepository.save(existingMedicalService);
                });
    }
}
