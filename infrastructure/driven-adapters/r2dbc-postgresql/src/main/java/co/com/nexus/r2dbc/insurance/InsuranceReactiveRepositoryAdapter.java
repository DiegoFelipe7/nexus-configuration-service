package co.com.nexus.r2dbc.insurance;

import co.com.nexus.model.insurance.InsuranceModel;
import co.com.nexus.model.insurance.gateways.InsuranceRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.insurance.mapper.InsuranceMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
    public InsuranceReactiveRepositoryAdapter(InsuranceReactiveRepository repository, ObjectMapper mapper) {

        super(repository, mapper, d -> mapper.map(d, InsuranceModel.InsuranceModelBuilder.class).build());
    }

    @Override
    public Mono<PagingResult<InsuranceModel>> findAllInsurance(QueryParams queryParams) {
        Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return this.repository.findAllBy(pageable)
                .collectList()
                .zipWith(this.repository.count())
                .map(tuple -> new PagingResult<>(
                        tuple.getT1().stream().map(InsuranceMapper::mapToModel).toList(),
                        queryParams.getPage(),
                        queryParams.getSize(),
                        tuple.getT2(),
                        (int) Math.ceil((double) tuple.getT2() / queryParams.getSize())
                ));
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL SEGURO NO EXISTE", HttpStatus.NOT_FOUND)))
                .flatMap(existingInsurance -> repository.delete(existingInsurance));
    }
}
