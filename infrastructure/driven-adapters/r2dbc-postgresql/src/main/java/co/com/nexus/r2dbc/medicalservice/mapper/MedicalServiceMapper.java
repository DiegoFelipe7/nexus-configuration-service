package co.com.nexus.r2dbc.medicalService.mapper;
import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.r2dbc.medicalService.MedicalService;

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
                .price(medicalService.getPrice())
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
                .description(medicalServiceModel.getDescription())
                .active(medicalServiceModel.isActive())
                .searchKey(medicalServiceModel.generateSearchKey())
                .updatedAt(medicalServiceModel.getUpdatedAt())
                .createdAt(medicalServiceModel.getCreatedAt())
                .build();
    }
}
