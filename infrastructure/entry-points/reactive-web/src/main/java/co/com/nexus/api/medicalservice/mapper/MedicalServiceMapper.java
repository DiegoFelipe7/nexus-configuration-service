package co.com.nexus.api.medicalservice.mapper;

import co.com.nexus.api.medicalservice.dto.MedicalServiceRequest;
import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.shared.pagination.QueryParams;
import org.springframework.web.reactive.function.server.ServerRequest;

import java.time.LocalDate;

public final class MedicalServiceMapper {
    private MedicalServiceMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static QueryParams mapToQueryParams(ServerRequest request) {
        return QueryParams.builder()
                .page(request.queryParam("page").map(Integer::parseInt).orElse(0))
                .size(request.queryParam("size").map(Integer::parseInt).orElse(10))
                .sortField(request.queryParam("sort").orElse("createdAt"))
                .build();

    }

    public static MedicalServiceModel mapToUserModel(MedicalServiceRequest request) {
        return MedicalServiceModel.builder()
                .code(request.getCode())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .updatedAt(LocalDate.now())
                .createdAt(LocalDate.now())
                .build();
    }
}
