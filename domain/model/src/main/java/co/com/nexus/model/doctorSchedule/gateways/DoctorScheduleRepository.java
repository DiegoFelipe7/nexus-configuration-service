package co.com.nexus.model.doctorSchedule.gateways;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.shared.pagination.PagingResult;
import co.com.nexus.model.shared.pagination.QueryParams;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.DayOfWeek;
import java.util.UUID;

public interface DoctorScheduleRepository {
    Mono<PagingResult<DoctorScheduleModel>> findAll(QueryParams queryParams);
    
    Mono<DoctorScheduleModel> findById(UUID id);
    
    Flux<DoctorScheduleModel> findByDoctorId(UUID doctorId);
    
    Flux<DoctorScheduleModel> findByDoctorIdAndDayOfWeek(UUID doctorId, DayOfWeek dayOfWeek);
    
    Flux<DoctorScheduleModel> findByDoctorIdAndActive(UUID doctorId, boolean active);
    
    Mono<DoctorScheduleModel> save(DoctorScheduleModel doctorSchedule);
    
    Mono<Void> deleteById(UUID id);
}