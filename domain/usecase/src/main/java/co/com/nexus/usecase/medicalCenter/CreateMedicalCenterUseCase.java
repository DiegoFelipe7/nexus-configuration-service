package co.com.nexus.usecase.medicalCenter;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.medicalCenter.gateways.MedicalCenterRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.enums.CenterType;
import co.com.nexus.model.shared.exception.NexusException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreateMedicalCenterUseCase implements Function<MedicalCenterModel, Mono<MedicalCenterModel>> {
    private final MedicalCenterRepository medicalCenterRepository;

    @Override
    public Mono<MedicalCenterModel> apply(MedicalCenterModel medicalCenterModel) {
        CenterType type = medicalCenterModel.getCenterType();
        if (type == CenterType.OTHER || type == CenterType.INDEPENDENT_DOCTOR_OFFICE) {
            medicalCenterModel.generateUniqueCode();
            return medicalCenterRepository.save(medicalCenterModel);
        }

        return medicalCenterRepository.findById(medicalCenterModel.getId())
                .flatMap(existing ->
                        Mono.error(new NexusException(
                                "A medical center with the same ID already exists.",
                                HttpStatus.BAD_REQUEST
                        ))
                )
                .switchIfEmpty(medicalCenterRepository.save(medicalCenterModel))
                .cast(MedicalCenterModel.class);


    }
}
