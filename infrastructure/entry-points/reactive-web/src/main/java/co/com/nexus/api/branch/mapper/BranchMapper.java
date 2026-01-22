package co.com.nexus.api.branch.mapper;

import co.com.nexus.api.branch.dto.BranchRequest;
import co.com.nexus.model.branch.BranchModel;

import java.time.LocalDateTime;

public final class BranchMapper {
    private BranchMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static BranchModel toModel(BranchRequest request) {
        return BranchModel.builder()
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