package co.com.nexus.r2dbc.documenttype;

import co.com.nexus.model.documenttype.DocumentTypeModel;
import co.com.nexus.model.documenttype.gateways.DocumentTypeRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.documenttype.mapper.DocumentTypeMapper;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class DocumentTypeReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        DocumentTypeModel,
        DocumentType,
        UUID,
        DocumentTypeReactiveRepository
        > implements DocumentTypeRepository {
    public DocumentTypeReactiveRepositoryAdapter(DocumentTypeReactiveRepository repository, ObjectMapper mapper) {

        super(repository, mapper, d -> mapper.map(d, DocumentTypeModel.DocumentTypeModelBuilder.class).build());
    }

    @Override
    public Mono<PagingResult<DocumentTypeModel>> findAllDocumentType(QueryParams queryParams) {
        Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return this.repository.findAllBy(pageable)
                .collectList()
                .zipWith(this.repository.count())
                .map(tuple -> new PagingResult<>(
                        tuple.getT1().stream().map(DocumentTypeMapper::mapToModel).toList(),
                        queryParams.getPage(),
                        queryParams.getSize(),
                        tuple.getT2(),
                        (int) Math.ceil((double) tuple.getT2() / queryParams.getSize())
                ));
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL TIPO DE DOCUMENTO NO EXISTE", HttpStatus.NOT_FOUND)))
                .flatMap(existingDocumentType -> repository.delete(existingDocumentType));
    }
}
