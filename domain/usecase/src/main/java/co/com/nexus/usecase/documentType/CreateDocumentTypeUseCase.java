package co.com.nexus.usecase.documentType;

import co.com.nexus.model.documentType.DocumentTypeModel;
import co.com.nexus.model.documentType.gateways.DocumentTypeRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreateDocumentTypeUseCase implements Function<DocumentTypeModel, Mono<DocumentTypeModel>> {
    private final DocumentTypeRepository documentTypeRepository;

    @Override
    public Mono<DocumentTypeModel> apply(DocumentTypeModel documentTypeModel) {
        return documentTypeRepository.save(documentTypeModel);
    }
}
