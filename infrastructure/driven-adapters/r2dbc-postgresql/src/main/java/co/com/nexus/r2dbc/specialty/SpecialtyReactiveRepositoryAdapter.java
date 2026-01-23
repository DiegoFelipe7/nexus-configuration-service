package co.com.nexus.r2dbc.specialty;

import co.com.nexus.model.specialty.SpecialtyModel;
import co.com.nexus.model.specialty.gateways.SpecialtyRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.medicalCenter.MedicalCenter;
import co.com.nexus.r2dbc.medicalCenter.mapper.MedicalCenterMapper;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import co.com.nexus.r2dbc.specialty.mapper.SpecialtyMapper;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import lombok.RequiredArgsConstructor;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class SpecialtyReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        SpecialtyModel, Specialty, UUID, SpecialtyReactiveRepository
        > implements SpecialtyRepository {
    private final R2dbcEntityTemplate template;

    public SpecialtyReactiveRepositoryAdapter(SpecialtyReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.map(d, SpecialtyModel.SpecialtyModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<SpecialtyModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), Specialty.class).collectList(),
                this.repository.count(),
                SpecialtyMapper::mapToModel
        );
    }

    @Override
    public Mono<SpecialtyModel> findById(UUID id) {
        return repository.findById(id)
                .map(SpecialtyMapper::mapToModel);
    }

    @Override
    public Mono<SpecialtyModel> save(SpecialtyModel specialtyModel) {
        return repository.save(SpecialtyMapper.mapToEntity(specialtyModel))
                .map(SpecialtyMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.deleteById(id);
    }
}
