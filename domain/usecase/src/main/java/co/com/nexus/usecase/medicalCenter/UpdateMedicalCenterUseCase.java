package co.com.nexus.usecase.medicalCenter;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.medicalCenter.gateways.MedicalCenterRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateMedicalCenterUseCase implements BiFunction<UUID, MedicalCenterModel, Mono<MedicalCenterModel>> {
    private final MedicalCenterRepository medicalCenterRepository;

    @Override
    public Mono<MedicalCenterModel> apply(UUID uuid, MedicalCenterModel medicalCenterModel) {
        return medicalCenterRepository.findById(uuid)
                .flatMap(existing -> {
                    existing.setNit(medicalCenterModel.getNit());
                    existing.setCenterType(medicalCenterModel.getCenterType());
                    existing.setName(medicalCenterModel.getName());
                    existing.setEmail(medicalCenterModel.getEmail());
                    existing.setPhone(medicalCenterModel.getPhone());
                    existing.setDescription(medicalCenterModel.getDescription());
                    existing.setAddress(medicalCenterModel.getAddress());
                    existing.setCountry(medicalCenterModel.getCountry());
                    existing.setCity(medicalCenterModel.getCity());
                    existing.setUpdatedAt(LocalDate.now());
                    return medicalCenterRepository.save(existing);
                });

    }
}
