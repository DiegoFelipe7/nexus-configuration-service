package co.com.nexus.usecase.documentType;

import co.com.nexus.model.documentType.DocumentTypeModel;
import co.com.nexus.model.documentType.gateways.DocumentTypeRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetDocumentTypeByIdUseCase implements Function<UUID, Mono<DocumentTypeModel>> {
    private final DocumentTypeRepository documentTypeRepository;

    @Override
    public Mono<DocumentTypeModel> apply(UUID id) {
        return documentTypeRepository.findById(id);
    }
}
