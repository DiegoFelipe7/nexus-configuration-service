package co.com.nexus.r2dbc.medicalCenterBranches;

import co.com.nexus.model.medicalCenterBranches.MedicalCenterBranchesModel;
import co.com.nexus.model.medicalCenterBranches.gateways.MedicalCenterBranchesRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.filter.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.medicalCenter.mapper.MedicalCenterMapper;
import co.com.nexus.r2dbc.medicalCenterBranches.mapper.MedicalCenterBranchesMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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

    public MedicalCenterBranchesReactiveRepositoryAdapter(MedicalCenterBranchesReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, MedicalCenterBranchesModel.MedicalCenterBranchesModelBuilder.class).build());
    }

    @Override
    public Mono<PagingResult<MedicalCenterBranchesModel>> findAll(QueryParams queryParams) {
        Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return PagingExecutor.execute(
                queryParams,
                this.repository.findAllBy(pageable).collectList(),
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