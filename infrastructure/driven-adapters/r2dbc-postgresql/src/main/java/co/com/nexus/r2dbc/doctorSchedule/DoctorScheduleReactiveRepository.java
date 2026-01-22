package co.com.nexus.r2dbc.doctorSchedule;


import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import java.util.UUID;

public interface DoctorScheduleReactiveRepository extends ReactiveCrudRepository<DoctorSchedule, UUID>, ReactiveQueryByExampleExecutor<DoctorSchedule> {
    

}