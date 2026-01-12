package co.com.nexus.api.medicalService.mapper;

import co.com.nexus.api.medicalService.dto.MedicalServiceRequest;
import co.com.nexus.model.medicalService.MedicalServiceModel;

import java.time.LocalDate;

public final class MedicalServiceMapper {
    private MedicalServiceMapper() {
        throw new IllegalStateException("Utility class");
    }


    public static MedicalServiceModel mapToUserModel(MedicalServiceRequest request) {
        return MedicalServiceModel.builder()
                .code(request.getCode())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .updatedAt(LocalDate.now())
                .createdAt(LocalDate.now())
                .build();
    }
}
