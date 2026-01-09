package co.com.nexus.usecase.documentType;

import co.com.nexus.model.documentType.gateways.DocumentTypeRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;
@RequiredArgsConstructor
public class DeleteDocumentUseCase implements Function<UUID, Mono<Void>> {
    private final DocumentTypeRepository documentTypeRepository;

    @Override
    public Mono<Void> apply(UUID id) {
        return documentTypeRepository.deleteById(id);
    }
}
