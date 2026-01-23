package co.com.nexus.r2dbc.consultingRoom;


import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;


import java.util.UUID;

public interface ConsultingRoomReactiveRepository extends ReactiveCrudRepository<ConsultingRoom, UUID>, ReactiveQueryByExampleExecutor<ConsultingRoom>, ReactiveSortingRepository<ConsultingRoom, UUID> {
}