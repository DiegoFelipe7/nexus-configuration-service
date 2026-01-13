package co.com.nexus.api.medicalCenterBranches.mapper;

import co.com.nexus.api.medicalCenterBranches.dto.MedicalCenterBranchesRequest;
import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;

import java.time.LocalDateTime;

public final class MedicalCenterBranchesMapper {
    private MedicalCenterBranchesMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static MedicalCenterBranchesModel mapToModel(MedicalCenterBranchesRequest request) {
        return MedicalCenterBranchesModel.builder()
                .medicalCenterId(request.getMedicalCenterId())
                .name(request.getName())
                .address(request.getAddress())
                .city(request.getCity())
                .country(request.getCountry())
                .email(request.getEmail())
                .active(Boolean.TRUE)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }
}