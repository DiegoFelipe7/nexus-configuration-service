package co.com.nexus.r2dbc.doctorSchedule;


import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface DoctorScheduleReactiveRepository extends ReactiveCrudRepository<DoctorSchedule, UUID>, ReactiveQueryByExampleExecutor<DoctorSchedule> {

    Flux<DoctorSchedule> findAllByDoctorId(UUID doctorId);
}