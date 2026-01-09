package co.com.nexus.model.documenttype.gateways;

import co.com.nexus.model.documenttype.DocumentTypeModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface DocumentTypeRepository {
    Mono<PagingResult<DocumentTypeModel>> findAllDocumentType(QueryParams queryParams);

    Mono<DocumentTypeModel> findById(UUID id);

    Mono<DocumentTypeModel> save(DocumentTypeModel documentType);

    Mono<Void> deleteById(UUID id);
}
