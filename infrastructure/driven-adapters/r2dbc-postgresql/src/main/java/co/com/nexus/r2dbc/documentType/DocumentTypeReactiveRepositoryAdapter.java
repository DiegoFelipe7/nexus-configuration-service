package co.com.nexus.r2dbc.documentType;

import co.com.nexus.model.documentType.DocumentTypeModel;
import co.com.nexus.model.documentType.gateways.DocumentTypeRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.documentType.mapper.DocumentTypeMapper;
import co.com.nexus.r2dbc.helper.PagingExecutor;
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
    public Mono<PagingResult<DocumentTypeModel>> findAll(QueryParams queryParams) {
        Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return PagingExecutor.execute(
                queryParams,
                this.repository.findAllBy(pageable).collectList(),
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
