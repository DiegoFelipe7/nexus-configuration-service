package co.com.nexus.usecase.documentType;

import co.com.nexus.model.documentType.DocumentTypeModel;
import co.com.nexus.model.documentType.gateways.DocumentTypeRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllDocumentTypeUseCase implements Function<QueryParams, Mono<PagingResult<DocumentTypeModel>>> {
    private final DocumentTypeRepository documentTypeRepository;

    @Override
    public Mono<PagingResult<DocumentTypeModel>> apply(QueryParams queryParams) {
        return documentTypeRepository.findAllDocumentType(queryParams);
    }
}
