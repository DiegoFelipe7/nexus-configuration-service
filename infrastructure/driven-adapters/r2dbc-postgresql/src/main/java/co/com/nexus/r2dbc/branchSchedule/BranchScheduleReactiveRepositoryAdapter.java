package co.com.nexus.r2dbc.branchSchedule;

import co.com.nexus.model.branchSchedule.BranchScheduleModel;
import co.com.nexus.model.branchSchedule.gateways.BranchScheduleRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.branchSchedule.mapper.BranchScheduleMapper;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.DayOfWeek;
import java.util.Comparator;
import java.util.UUID;

@Repository
public class BranchScheduleReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        BranchScheduleModel,
        BranchSchedule,
        UUID,
        BranchScheduleReactiveRepository
        > implements BranchScheduleRepository {


    public BranchScheduleReactiveRepositoryAdapter(BranchScheduleReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, BranchScheduleModel.BranchScheduleModelBuilder.class).build());

    }

    @Override
    public Flux<BranchScheduleModel> findAllById(UUID id) {
        return this.repository.findAllByBranchId(id)
                .map(BranchScheduleMapper::mapToModel)
                .sort(Comparator.comparing(BranchScheduleModel::getDayOfWeek))
                .switchIfEmpty(Mono.error(new NexusException("HORARIO DE SUCURSAL NO ENCONTRADO", HttpStatus.NOT_FOUND)));
    }

    @Override
    public Mono<BranchScheduleModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("HORARIO DE SUCURSAL NO ENCONTRADO", HttpStatus.NOT_FOUND)))
                .map(BranchScheduleMapper::mapToModel);
    }


    @Override
    public Mono<BranchScheduleModel> save(BranchScheduleModel branchScheduleModel) {
        return this.repository.save(BranchScheduleMapper.mapToEntity(branchScheduleModel))
                .map(BranchScheduleMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("HORARIO DE SUCURSAL NO ENCONTRADO", HttpStatus.NOT_FOUND)))
                .flatMap(existingSchedule -> repository.delete(existingSchedule));
    }
}