package co.com.nexus.api.insurance.mapper;

import co.com.nexus.api.insurance.dto.InsuranceRequest;
import co.com.nexus.model.insurance.InsuranceModel;

import java.time.LocalDate;

public final class InsuranceMapper {
    private InsuranceMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static InsuranceModel toModel(InsuranceRequest request) {
        return InsuranceModel.builder()
                .name(request.getName())
                .policyNumber(request.getPolicyNumber())
                .type(request.getType())
                .active(Boolean.TRUE)
                .updatedAt(LocalDate.now())
                .createdAt(LocalDate.now())
                .build();
    }
}
