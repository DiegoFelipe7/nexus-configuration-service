package co.com.nexus.api.insurance.mapper;

import co.com.nexus.api.insurance.dto.InsuranceRequest;
import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.shared.pagination.QueryParams;
import org.springframework.web.reactive.function.server.ServerRequest;

import java.time.LocalDate;

public final class InsuranceMapper {
    private InsuranceMapper() {
        throw new IllegalStateException("Utility class");
    }
    public static QueryParams mapToQueryParams(ServerRequest request) {
        return QueryParams.builder()
                .page(request.queryParam("page").map(Integer::parseInt).orElse(0))
                .size(request.queryParam("size").map(Integer::parseInt).orElse(10))
                .sortField(request.queryParam("sort").orElse("createdAt"))
                .build();

    }

    public static InsuranceModel mapToUserModel(InsuranceRequest request) {
        return InsuranceModel.builder()
                .name(request.getName())
                .policyNumber(request.getPolicyNumber())
                .type(request.getType())
                .updatedAt(LocalDate.now())
                .createdAt(LocalDate.now())
                .build();
    }
}
