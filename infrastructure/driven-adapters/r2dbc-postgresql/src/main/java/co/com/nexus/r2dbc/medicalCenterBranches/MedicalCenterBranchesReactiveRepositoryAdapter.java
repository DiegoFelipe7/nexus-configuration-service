package co.com.nexus.r2dbc.medicalCenterBranches;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.medicalCenterBranches.gateways.MedicalCenterBranchesRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.medicalCenterBranches.mapper.MedicalCenterBranchesMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class MedicalCenterBranchesReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        MedicalCenterBranchesModel,
        MedicalCenterBranches,
        UUID,
        MedicalCenterBranchesReactiveRepository
        > implements MedicalCenterBranchesRepository {
    private final R2dbcEntityTemplate template;
    public MedicalCenterBranchesReactiveRepositoryAdapter(MedicalCenterBranchesReactiveRepository repository, ObjectMapper mapper , R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.map(d, MedicalCenterBranchesModel.MedicalCenterBranchesModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<MedicalCenterBranchesModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), MedicalCenterBranches.class).collectList(),
                this.repository.count(),
                MedicalCenterBranchesMapper::mapToModel
        );
    }

    @Override
    public Mono<MedicalCenterBranchesModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("SUCURSAL DE CENTRO MEDICO NO ENCONTRADA", HttpStatus.NOT_FOUND)))
                .map(MedicalCenterBranchesMapper::mapToModel);

    }

    @Override
    public Mono<MedicalCenterBranchesModel> save(MedicalCenterBranchesModel medicalCenterBranchesModel) {
        return this.repository.save(MedicalCenterBranchesMapper.mapToEntity(medicalCenterBranchesModel))
                .map(MedicalCenterBranchesMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("SUCURSAL DE CENTRO MÉDICO NO ENCONTRADA", HttpStatus.NOT_FOUND)))
                .flatMap(existingMedicalService -> repository.delete(existingMedicalService));
    }
}