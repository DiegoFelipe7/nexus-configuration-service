package co.com.nexus.r2dbc.branch.mapper;

import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.r2dbc.branch.Branch;

public final class BranchMapper {
    private BranchMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static BranchModel mapToModel(Branch branch) {
        return BranchModel.builder()
                .id(branch.getId())
                .medicalCenterId(branch.getMedicalCenterId())
                .name(branch.getName())
                .address(branch.getAddress())
                .city(branch.getCity())
                .country(branch.getCountry())
                .email(branch.getEmail())
                .searchKey(branch.getSearchKey())
                .phone(branch.getPhone())
                .active(branch.isActive())
                .createdAt(branch.getCreatedAt())
                .updatedAt(branch.getUpdatedAt())
                .build();
    }

    public static Branch mapToEntity(BranchModel branch) {
        return Branch.builder()
                .id(branch.getId())
                .medicalCenterId(branch.getMedicalCenterId())
                .name(branch.getName())
                .address(branch.getAddress())
                .city(branch.getCity())
                .country(branch.getCountry())
                .email(branch.getEmail())
                .phone(branch.getPhone())
                .searchKey(branch.generateSearchKey())
                .active(branch.isActive())
                .createdAt(branch.getCreatedAt())
                .updatedAt(branch.getUpdatedAt())
                .build();
    }
}