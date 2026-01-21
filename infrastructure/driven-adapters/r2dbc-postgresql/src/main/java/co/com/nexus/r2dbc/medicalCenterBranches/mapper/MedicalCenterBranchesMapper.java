package co.com.nexus.r2dbc.medicalCenterBranches.mapper;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.r2dbc.medicalCenterBranches.MedicalCenterBranches;

public final class MedicalCenterBranchesMapper {
    private MedicalCenterBranchesMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static MedicalCenterBranchesModel mapToModel(MedicalCenterBranches medicalCenterBranches) {
        return MedicalCenterBranchesModel.builder()
                .id(medicalCenterBranches.getId())
                .medicalCenterId(medicalCenterBranches.getMedicalCenterId())
                .name(medicalCenterBranches.getName())
                .address(medicalCenterBranches.getAddress())
                .city(medicalCenterBranches.getCity())
                .country(medicalCenterBranches.getCountry())
                .email(medicalCenterBranches.getEmail())
                .searchKey(medicalCenterBranches.getSearchKey())
                .phone(medicalCenterBranches.getPhone())
                .active(medicalCenterBranches.isActive())
                .createdAt(medicalCenterBranches.getCreatedAt())
                .updatedAt(medicalCenterBranches.getUpdatedAt())
                .build();
    }

    public static MedicalCenterBranches mapToEntity(MedicalCenterBranchesModel medicalCenterBranches) {
        return MedicalCenterBranches.builder()
                .id(medicalCenterBranches.getId())
                .medicalCenterId(medicalCenterBranches.getMedicalCenterId())
                .name(medicalCenterBranches.getName())
                .address(medicalCenterBranches.getAddress())
                .city(medicalCenterBranches.getCity())
                .country(medicalCenterBranches.getCountry())
                .email(medicalCenterBranches.getEmail())
                .phone(medicalCenterBranches.getPhone())
                .searchKey(medicalCenterBranches.generateSearchKey())
                .active(medicalCenterBranches.isActive())
                .createdAt(medicalCenterBranches.getCreatedAt())
                .updatedAt(medicalCenterBranches.getUpdatedAt())
                .build();
    }
}