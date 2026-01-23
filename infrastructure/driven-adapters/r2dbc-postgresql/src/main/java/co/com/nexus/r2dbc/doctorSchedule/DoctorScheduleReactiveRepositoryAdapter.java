package co.com.nexus.r2dbc.doctorSchedule;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.doctorSchedule.gateways.DoctorScheduleRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.doctorSchedule.mapper.DoctorScheduleMapper;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import co.com.nexus.r2dbc.shared.BaseCriteria;
import co.com.nexus.r2dbc.shared.PagingExecutor;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.DayOfWeek;
import java.util.UUID;

@Repository
public class DoctorScheduleReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        DoctorScheduleModel,
        DoctorSchedule,
        UUID,
        DoctorScheduleReactiveRepository
        > implements DoctorScheduleRepository {

    private final R2dbcEntityTemplate template;

    public DoctorScheduleReactiveRepositoryAdapter(DoctorScheduleReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.map(d, DoctorScheduleModel.DoctorScheduleModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<PagingResult<DoctorScheduleModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), DoctorSchedule.class).collectList(),
                this.repository.count(),
                DoctorScheduleMapper::mapToModel
        );
    }

    @Override
    public Mono<DoctorScheduleModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("HORARIO DE DOCTOR NO ENCONTRADO", HttpStatus.NOT_FOUND)))
                .map(DoctorScheduleMapper::mapToModel);
    }

    @Override
    public Flux<DoctorScheduleModel> findAllByDoctorId(UUID doctorId) {
        return this.repository.findAllByDoctorId(doctorId)
                .map(DoctorScheduleMapper::mapToModel);
    }





    @Override
    public Mono<DoctorScheduleModel> save(DoctorScheduleModel doctorScheduleModel) {
        return this.repository.save(DoctorScheduleMapper.mapToEntity(doctorScheduleModel))
                .map(DoctorScheduleMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("HORARIO DE DOCTOR NO ENCONTRADO", HttpStatus.NOT_FOUND)))
                .flatMap(existingSchedule -> repository.delete(existingSchedule));
    }
}