package co.com.nexus.usecase.doctorSchedule;

import co.com.nexus.model.doctorSchedule.DoctorScheduleModel;
import co.com.nexus.model.doctorSchedule.gateways.DoctorScheduleRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.function.Function;

@RequiredArgsConstructor
public class CreateDoctorScheduleUseCase implements Function<DoctorScheduleModel, Mono<DoctorScheduleModel>> {
    private final DoctorScheduleRepository doctorScheduleRepository;

    @Override
    public Mono<DoctorScheduleModel> apply(DoctorScheduleModel doctorScheduleModel) {
        return Mono.just(doctorScheduleModel)
                .filter(schedule -> schedule.isValidTimeRange())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Invalid time range: start time must be before end time")))
                .filter(schedule -> schedule.isValidSlotMinutes())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Invalid slot minutes: must be between 1 and 480")))
                .map(schedule -> schedule.toBuilder()
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build())
                .flatMap(doctorScheduleRepository::save);
    }
}