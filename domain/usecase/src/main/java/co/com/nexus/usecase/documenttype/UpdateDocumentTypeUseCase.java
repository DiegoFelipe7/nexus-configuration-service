package co.com.nexus.usecase.documenttype;

import co.com.nexus.model.documenttype.DocumentTypeModel;
import co.com.nexus.model.documenttype.gateways.DocumentTypeRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateDocumentTypeUseCase implements BiFunction<UUID, DocumentTypeModel, Mono<DocumentTypeModel>> {
    private final DocumentTypeRepository documentTypeRepository;

    @Override
    public Mono<DocumentTypeModel> apply(UUID uuid, DocumentTypeModel documentTypeModel) {
        return documentTypeRepository.findById(uuid)
                .flatMap(existingDocumentType -> {
                    existingDocumentType.setCode(documentTypeModel.getCode());
                    existingDocumentType.setName(documentTypeModel.getName());
                    existingDocumentType.setDescription(documentTypeModel.getDescription());
                    existingDocumentType.setActive(documentTypeModel.isActive());
                    existingDocumentType.setUpdatedAt(LocalDate.now());

                    return documentTypeRepository.save(existingDocumentType);
                });
    }
}
