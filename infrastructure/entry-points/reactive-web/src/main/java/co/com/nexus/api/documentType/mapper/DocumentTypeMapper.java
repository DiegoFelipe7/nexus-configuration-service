package co.com.nexus.api.documentType.mapper;

import co.com.nexus.api.documentType.dto.DocumentTypeRequest;
import co.com.nexus.model.documentType.DocumentTypeModel;
import co.com.nexus.model.shared.pagination.QueryParams;
import org.springframework.web.reactive.function.server.ServerRequest;

import java.time.LocalDate;

public final class DocumentTypeMapper {
    private DocumentTypeMapper() {
        throw new IllegalStateException("Utility class");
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
