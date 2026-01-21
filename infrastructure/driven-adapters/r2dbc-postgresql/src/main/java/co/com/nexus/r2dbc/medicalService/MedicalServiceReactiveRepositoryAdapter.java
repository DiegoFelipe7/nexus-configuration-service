package co.com.nexus.r2dbc.medicalService;

import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.medicalService.mapper.MedicalServiceMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class MedicalServiceReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        MedicalServiceModel,
        MedicalService,
        UUID,
        MedicalServiceReactiveRepository
        > implements MedicalServiceRepository {
    private final R2dbcEntityTemplate template;

    public MedicalServiceReactiveRepositoryAdapter(MedicalServiceReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {

        super(repository, mapper, d -> mapper.map(d, MedicalServiceModel.MedicalServiceModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<MedicalServiceModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), MedicalService.class).collectList(),
                this.repository.count(),
                MedicalServiceMapper::mapToModel
        );

    }

    @Override
    public Mono<MedicalServiceModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL SERVICIO MÉDICO NO EXISTE", HttpStatus.NOT_FOUND)))
                .map(MedicalServiceMapper::mapToModel);

    }

    @Override
    public Mono<MedicalServiceModel> save(MedicalServiceModel documentTypeModel) {
        return this.repository.save(MedicalServiceMapper.mapToEntity(documentTypeModel))
                .map(MedicalServiceMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL SERVICIO MÉDICO NO EXISTE", HttpStatus.NOT_FOUND)))
                .flatMap(existingMedicalService -> repository.delete(existingMedicalService));
    }
}
