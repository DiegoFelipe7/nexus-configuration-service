package co.com.nexus.r2dbc.medicalCenter;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.medicalCenter.gateways.MedicalCenterRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.medicalCenter.mapper.MedicalCenterMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class MedicalCenterReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        MedicalCenterModel,
        MedicalCenter,
        UUID,
        MedicalCenterReactiveRepository
        > implements MedicalCenterRepository {
    private final R2dbcEntityTemplate template;

    public MedicalCenterReactiveRepositoryAdapter(MedicalCenterReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.map(d, MedicalCenterModel.MedicalCenterModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<MedicalCenterModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), MedicalCenter.class).collectList(),
                this.repository.count(),
                MedicalCenterMapper::mapToModel
        );

    }

    @Override
    public Mono<MedicalCenterModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL CENTRO MÉDICO NO EXISTE", HttpStatus.NOT_FOUND)))
                .map(MedicalCenterMapper::mapToModel);

    }

    @Override
    @Transactional
    public Mono<MedicalCenterModel> save(MedicalCenterModel medicalCenterModel) {
        return this.repository.save(MedicalCenterMapper.mapToEntity(medicalCenterModel))
                .map(MedicalCenterMapper::mapToModel);
    }

    @Override
    public Mono<MedicalCenterModel> findByNit(String nit) {
        return this.repository.findByNit(nit)
                .map(MedicalCenterMapper::mapToModel)
                .flatMap(ele -> Mono.error(new NexusException("EL NIT YA SE ENCUENTRA REGISTRADO", HttpStatus.BAD_REQUEST)));
    }

}
