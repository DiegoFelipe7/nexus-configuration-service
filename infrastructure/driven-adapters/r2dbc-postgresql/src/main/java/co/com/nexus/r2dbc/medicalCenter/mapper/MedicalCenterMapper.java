package co.com.nexus.r2dbc.medicalCenter.mapper;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.r2dbc.medicalCenter.MedicalCenter;

public final class MedicalCenterMapper {
    private MedicalCenterMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static MedicalCenterModel mapToModel(MedicalCenter medicalCenter) {
        return MedicalCenterModel.builder()
                .id(medicalCenter.getId())
                .centerType(medicalCenter.getCenterType())
                .nit(medicalCenter.getNit())
                .name(medicalCenter.getName())
                .address(medicalCenter.getAddress())
                .phone(medicalCenter.getPhone())
                .description(medicalCenter.getDescription())
                .country(medicalCenter.getCountry())
                .searchKey(medicalCenter.getSearchKey())
                .email(medicalCenter.getEmail())
                .city(medicalCenter.getCity())
                .updatedAt(medicalCenter.getUpdatedAt())
                .createdAt(medicalCenter.getCreatedAt())
                .build();

    }

    public static MedicalCenter mapToEntity(MedicalCenterModel medicalCenterModel) {
        return MedicalCenter.builder()
                .id(medicalCenterModel.getId())
                .centerType(medicalCenterModel.getCenterType())
                .nit(medicalCenterModel.getNit())
                .name(medicalCenterModel.getName())
                .address(medicalCenterModel.getAddress())
                .phone(medicalCenterModel.getPhone())
                .description(medicalCenterModel.getDescription())
                .country(medicalCenterModel.getCountry())
                .searchKey(medicalCenterModel.generateSearchKey())
                .email(medicalCenterModel.getEmail())
                .city(medicalCenterModel.getCity())
                .updatedAt(medicalCenterModel.getUpdatedAt())
                .createdAt(medicalCenterModel.getCreatedAt())
                .build();
    }
}
