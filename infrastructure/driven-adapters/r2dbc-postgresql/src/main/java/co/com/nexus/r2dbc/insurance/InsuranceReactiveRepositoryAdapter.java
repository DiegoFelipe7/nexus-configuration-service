package co.com.nexus.r2dbc.insurance;

import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.insurance.gateways.InsuranceRepository;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.insurance.mapper.InsuranceMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class InsuranceReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        InsuranceModel,
        Insurance,
        UUID,
        InsuranceReactiveRepository
        > implements InsuranceRepository {
    private final R2dbcEntityTemplate template;

    public InsuranceReactiveRepositoryAdapter(InsuranceReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.map(d, InsuranceModel.InsuranceModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<InsuranceModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), Insurance.class).collectList(),
                this.repository.count(),
                InsuranceMapper::mapToModel
        );
    }

    @Override
    public Mono<InsuranceModel> findById(UUID id) {
        return this.repository.findById(id)
                .map(InsuranceMapper::mapToModel);
    }

    @Override
    public Mono<InsuranceModel> save(InsuranceModel insurance) {
        return this.repository.save(InsuranceMapper.mapToEntity(insurance))
                .map(InsuranceMapper::mapToModel);
    }
}
