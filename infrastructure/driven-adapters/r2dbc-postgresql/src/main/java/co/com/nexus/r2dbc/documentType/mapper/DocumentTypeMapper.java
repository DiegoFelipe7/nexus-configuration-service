package co.com.nexus.r2dbc.documentType.mapper;

import co.com.nexus.model.documentType.DocumentTypeModel;
import co.com.nexus.r2dbc.documentType.DocumentType;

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
                .searchKey(documentType.getSearchKey())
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
                .searchKey(documentTypeModel.generateSearchKey())
                .updatedAt(documentTypeModel.getUpdatedAt())
                .createdAt(documentTypeModel.getCreatedAt())
                .build();
    }
}
