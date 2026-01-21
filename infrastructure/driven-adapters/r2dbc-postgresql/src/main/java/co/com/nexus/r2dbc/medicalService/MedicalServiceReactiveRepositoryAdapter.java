package co.com.nexus.r2dbc.medicalService;

import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.filter.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.medicalService.mapper.MedicalServiceMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
    public MedicalServiceReactiveRepositoryAdapter(MedicalServiceReactiveRepository repository, ObjectMapper mapper) {

        super(repository, mapper, d -> mapper.map(d, MedicalServiceModel.MedicalServiceModelBuilder.class).build());
    }

    @Override
    public Mono<PagingResult<MedicalServiceModel>> findAll(QueryParams queryParams) {
        Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return PagingExecutor.execute(
                queryParams,
                this.repository.findAllBy(pageable).collectList(),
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
