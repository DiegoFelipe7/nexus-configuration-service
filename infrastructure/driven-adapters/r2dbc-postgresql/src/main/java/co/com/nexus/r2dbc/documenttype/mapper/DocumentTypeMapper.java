package co.com.nexus.r2dbc.documenttype.mapper;

import co.com.nexus.model.documenttype.DocumentTypeModel;
import co.com.nexus.r2dbc.documenttype.DocumentType;

public final class DocumentTypeMapper {
    private DocumentTypeMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static DocumentTypeModel mapToModel(DocumentType documentType) {
        return DocumentTypeModel.builder()
                .id(documentType.getId())
                .code(documentType.getCode())
                .name(documentType.getName())
                .description(documentType.getDescription())
                .active(documentType.isActive())
                .updatedAt(documentType.getUpdatedAt())
                .createdAt(documentType.getCreatedAt())
                .build();
    }

    public static DocumentType mapToEntity(DocumentTypeModel documentTypeModel) {
        return DocumentType.builder()
                .id(documentTypeModel.getId())
                .code(documentTypeModel.getCode())
                .name(documentTypeModel.getName())
                .description(documentTypeModel.getDescription())
                .active(documentTypeModel.isActive())
                .updatedAt(documentTypeModel.getUpdatedAt())
                .createdAt(documentTypeModel.getCreatedAt())
                .build();
    }
}
