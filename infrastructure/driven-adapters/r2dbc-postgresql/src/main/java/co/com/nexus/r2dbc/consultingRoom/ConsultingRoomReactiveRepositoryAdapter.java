package co.com.nexus.r2dbc.consultingRoom;

import co.com.nexus.model.consultingRoom.ConsultingRoomModel;
import co.com.nexus.model.consultingRoom.gateways.ConsultingRoomRepository;
import co.com.nexus.model.shared.constants.HttpStatus;
import co.com.nexus.model.shared.exception.NexusException;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import co.com.nexus.r2dbc.consultingRoom.mapper.ConsultingRoomMapper;
import co.com.nexus.r2dbc.filter.PagingExecutor;
import co.com.nexus.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class ConsultingRoomReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        ConsultingRoomModel,
        ConsultingRoom,
        UUID,
        ConsultingRoomReactiveRepository
        > implements ConsultingRoomRepository {

    public ConsultingRoomReactiveRepositoryAdapter(ConsultingRoomReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, ConsultingRoomModel.ConsultingRoomModelBuilder.class).build());
    }

    @Override
    public Mono<PagingResult<ConsultingRoomModel>> findAll(QueryParams queryParams) {
        Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return PagingExecutor.execute(
                queryParams,
                this.repository.findAllBy(pageable).collectList(),
                this.repository.count(),
                ConsultingRoomMapper::mapToModel
        );
    }

    @Override
    public Mono<ConsultingRoomModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("SALA DE CONSULTA NO ENCONTRADA", HttpStatus.NOT_FOUND)))
                .map(ConsultingRoomMapper::mapToModel);
    }

    @Override
    public Mono<ConsultingRoomModel> save(ConsultingRoomModel consultingRoomModel) {
        return this.repository.save(ConsultingRoomMapper.mapToEntity(consultingRoomModel))
                .map(ConsultingRoomMapper::mapToModel);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return this.repository.deleteById(id);
    }
}