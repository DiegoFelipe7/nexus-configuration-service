package co.com.nexus.r2dbc.medicalservice.mapper;

import co.com.nexus.model.medicalservice.MedicalServiceModel;
import co.com.nexus.r2dbc.medicalservice.MedicalService;

public final class MedicalServiceMapper {
    private MedicalServiceMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static MedicalServiceModel mapToModel(MedicalService medicalService) {
        return MedicalServiceModel.builder()
                .id(medicalService.getId())
                .code(medicalService.getCode())
                .name(medicalService.getName())
                .description(medicalService.getDescription())
                .active(medicalService.isActive())
                .updatedAt(medicalService.getUpdatedAt())
                .createdAt(medicalService.getCreatedAt())
                .build();
    }

    public static MedicalService mapToEntity(MedicalServiceModel medicalServiceModel) {
        return MedicalService.builder()
                .id(medicalServiceModel.getId())
                .code(medicalServiceModel.getCode())
                .name(medicalServiceModel.getName())
                .description(medicalServiceModel.getDescription())
                .active(medicalServiceModel.isActive())
                .updatedAt(medicalServiceModel.getUpdatedAt())
                .createdAt(medicalServiceModel.getCreatedAt())
                .build();
    }
}
