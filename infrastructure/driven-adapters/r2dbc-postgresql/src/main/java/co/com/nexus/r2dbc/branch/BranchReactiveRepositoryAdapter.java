package co.com.nexus.r2dbc.branch;

import co.com.nexus.model.branch.BranchModel;
import co.com.nexus.model.branch.gateways.BranchRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.branch.mapper.BranchMapper;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class BranchReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        BranchModel,
        Branch,
        UUID,
        BranchReactiveRepository
        > implements BranchRepository {

    public BranchReactiveRepositoryAdapter(BranchReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, BranchModel.BranchModelBuilder.class).build());

    }

    @Override
    public Flux<BranchModel> findAll() {
        return this.repository.findAll()
                .map(BranchMapper::mapToModel);
    }

    @Override
    public Mono<BranchModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("SUCURSAL DE CENTRO MEDICO NO ENCONTRADA", HttpStatus.NOT_FOUND)))
                .map(BranchMapper::mapToModel);

    }

    @Override
    public Mono<BranchModel> save(BranchModel branchModel) {
        return this.repository.save(BranchMapper.mapToEntity(branchModel))
                .map(BranchMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("SUCURSAL DE CENTRO MÉDICO NO ENCONTRADA", HttpStatus.NOT_FOUND)))
                .flatMap(existingMedicalService -> repository.delete(existingMedicalService));
    }
}