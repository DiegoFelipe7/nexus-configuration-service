package co.com.nexus.api.medicalCenter.mapper;

import co.com.nexus.api.insurance.dto.InsuranceRequest;
import co.com.nexus.api.medicalCenter.dto.MedicalCenterRequest;
import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.shared.enums.CenterType;

import java.time.LocalDate;

public final class MedicalCenterMapper {
    private MedicalCenterMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static MedicalCenterModel mapToMedicalCenterModel(MedicalCenterRequest request) {
        return MedicalCenterModel.builder()
                .name(request.getNit())
                .centerType(request.getCenterType())
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .description(request.getDescription())
                .address(request.getAddress())
                .country(request.getCountry())
                .city(request.getCity())
                .updatedAt(LocalDate.now())
                .createdAt(LocalDate.now())
                .build();
    }
}
