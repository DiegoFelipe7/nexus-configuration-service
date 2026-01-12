package co.com.nexus.r2dbc.medicalCenter;

import co.com.nexus.model.medicalCenter.MedicalCenterModel;
import co.com.nexus.model.medicalCenter.gateways.MedicalCenterRepository;
import co.com.nexus.model.medicalService.MedicalServiceModel;
import co.com.nexus.model.medicalService.gateways.MedicalServiceRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.filter.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.medicalCenter.mapper.MedicalCenterMapper;
import co.com.nexus.r2dbc.medicalService.MedicalService;
import co.com.nexus.r2dbc.medicalService.mapper.MedicalServiceMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class MedicalCenterReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        MedicalCenterModel,
        MedicalCenter,
        UUID,
        MedicalCenterReactiveRepository
        > implements MedicalCenterRepository {
    public MedicalCenterReactiveRepositoryAdapter(MedicalCenterReactiveRepository repository, ObjectMapper mapper) {

        super(repository, mapper, d -> mapper.map(d, MedicalCenterModel.MedicalCenterModelBuilder.class).build());
    }

    @Override
    public Mono<PagingResult<MedicalCenterModel>> findAll(QueryParams queryParams) {
        Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return PagingExecutor.execute(
                queryParams,
                this.repository.findAllBy(pageable).collectList(),
                this.repository.count(),
                MedicalCenterMapper::mapToModel
        );

    }

    @Override
    public Mono<MedicalCenterModel> findById(UUID id) {
        return super.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("EL CENTRO MÉDICO NO EXISTE", HttpStatus.NOT_FOUND)));

    }

    @Override
    public Mono<MedicalCenterModel> save(MedicalCenterModel medicalCenterModel) {
        return super.save(medicalCenterModel);
    }

}
