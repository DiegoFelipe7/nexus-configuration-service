package co.com.nexus.r2dbc.documentType;

import co.com.nexus.model.documentType.DocumentTypeModel;
import co.com.nexus.model.documentType.gateways.DocumentTypeRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.documentType.mapper.DocumentTypeMapper;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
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
    private final R2dbcEntityTemplate template;

    public DocumentTypeReactiveRepositoryAdapter(DocumentTypeReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.map(d, DocumentTypeModel.DocumentTypeModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<DocumentTypeModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), DocumentType.class).collectList(),
                this.repository.count(),
                DocumentTypeMapper::mapToModel
        );
    }


    @Override
    public Mono<DocumentTypeModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL TIPO DE DOCUMENTO NO ENCONTRADO", HttpStatus.NOT_FOUND)))
                .map(DocumentTypeMapper::mapToModel);
    }

    @Override
    public Mono<DocumentTypeModel> save(DocumentTypeModel documentTypeModel) {
        return this.repository.save(DocumentTypeMapper.mapToEntity(documentTypeModel))
                .map(DocumentTypeMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL TIPO DE DOCUMENTO NO EXISTE", HttpStatus.NOT_FOUND)))
                .flatMap(existingDocumentType -> repository.delete(existingDocumentType));
    }
}
