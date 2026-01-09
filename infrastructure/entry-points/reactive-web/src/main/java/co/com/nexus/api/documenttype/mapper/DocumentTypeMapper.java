package co.com.nexus.api.documenttype.mapper;

import co.com.nexus.api.documenttype.dto.DocumentTypeRequest;
import co.com.nexus.model.documenttype.DocumentTypeModel;
import co.com.nexus.model.shared.pagination.QueryParams;
import org.springframework.web.reactive.function.server.ServerRequest;

import java.time.LocalDate;

public final class DocumentTypeMapper {
    private DocumentTypeMapper() {
        throw new IllegalStateException("Utility class");
    }
    public static QueryParams mapToQueryParams(ServerRequest request) {
        return QueryParams.builder()
                .page(request.queryParam("page").map(Integer::parseInt).orElse(0))
                .size(request.queryParam("size").map(Integer::parseInt).orElse(10))
                .sortField(request.queryParam("sort").orElse("createdAt"))
                .build();

    }

    public static DocumentTypeModel mapToUserModel(DocumentTypeRequest request) {
        return DocumentTypeModel.builder()
                .code(request.getCode())
                .name(request.getName())
                .description(request.getDescription())
                .updatedAt(LocalDate.now())
                .createdAt(LocalDate.now())
                .build();
    }
}
