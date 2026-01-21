package co.com.nexus.r2dbc.insurance.mapper;

import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.r2dbc.insurance.Insurance;

public final class InsuranceMapper {
    private InsuranceMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static InsuranceModel mapToModel(Insurance insurance) {
        return InsuranceModel.builder()
                .id(insurance.getId())
                .name(insurance.getName())
                .policyNumber(insurance.getPolicyNumber())
                .type(insurance.getType())
                .active(insurance.isActive())
                .searchKey(insurance.getSearchKey())
                .updatedAt(insurance.getUpdatedAt())
                .createdAt(insurance.getCreatedAt())
                .build();


    }

    public static Insurance mapToEntity(InsuranceModel insuranceModel) {
        return Insurance.builder()
                .id(insuranceModel.getId())
                .name(insuranceModel.getName())
                .policyNumber(insuranceModel.getPolicyNumber())
                .type(insuranceModel.getType())
                .active(insuranceModel.isActive())
                .searchKey(insuranceModel.generateSearchKey())
                .updatedAt(insuranceModel.getUpdatedAt())
                .createdAt(insuranceModel.getCreatedAt())
                .build();
    }
}
